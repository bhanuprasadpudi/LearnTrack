package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    /* Business logic for Enrollment is in this EnrollmentService class.
    For example, we can have methods like:
    - enroll Student,
    - list enrollments,
    - find enrollment,
    - set enrollment status, etc.
     */

    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Enroll as student to a course
    public Enrollment enrollStudent(String studentId, String courseId) {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new InvalidInputException("Student with id " + studentId + " is not active and cannot be enrolled.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Course with id " + courseId + " is not active and cannot be enrolled.");
        }

        Enrollment enrollment = new Enrollment(IdGenerator.generateEnrollmentId(), studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
        enrollments.add(enrollment);
        return enrollment;
    }

    // List enrollments
    public List<Enrollment> listEnrollments() {
        if(enrollments.isEmpty()){
            throw new EntityNotFoundException("No enrollments found!!!");
        }
        return enrollments;
    }

    // Get enrollment with student id.
    public List<Enrollment> findEnrollmentsByStudentId(String studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)) {
                result.add(e);
            }
        }
        if(result.isEmpty()){
            throw new EntityNotFoundException("No enrollments found for student with id " + studentId);
        }
        return result;
    }

    // Find enrollment with enrollment ID.
    public Enrollment findEnrollmentById(String id){
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment with id " + id + " not found.");
    }

    // Set status as completed.
    public void markCompleted(String enrollmentId){
        findEnrollmentById(enrollmentId).setStatus(EnrollmentStatus.COMPLETED);
    }

    // Set status as Cancelled.
    public void markCancelled(String enrollmentId){
        findEnrollmentById(enrollmentId).setStatus(EnrollmentStatus.CANCELLED);
    }

}