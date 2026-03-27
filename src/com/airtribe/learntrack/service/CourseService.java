package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    /* Business logic for Course is in this CourseService class.
    For example, we can have methods like:
    - Add Course,
    - list courses,
    - find course,
    - deactivate course, etc.
     */

    private final List<Course> courses = new ArrayList<>();

    // Add a course
    public Course addCourse(String courseName, String description, int durationInWeeks){
        if(!InputValidator.isPresent(courseName) || !InputValidator.isPresent(description)){
            throw new IllegalArgumentException("Course name and description is required");
        }
        if(!InputValidator.isPositive(durationInWeeks)){
            throw new IllegalArgumentException("Duration must be a positive number");
        }

        Course course = new Course(IdGenerator.generateCourseId(), courseName, description, durationInWeeks, true);
        courses.add(course);
        return course;
    }

    // List of courses
    public List<Course> listCourses(){
        if(courses.isEmpty()){
            throw new EntityNotFoundException("No courses found!!!");
        }
        return courses;
    }

    // List of Active courses
    public List<Course> listActiveCourses(){
        List<Course> activeCourses = new ArrayList<>();
        for(Course course : courses){
            if(course.isActive()){
                activeCourses.add(course);
            }
        }
        if(activeCourses.isEmpty()){
            throw new EntityNotFoundException("No active courses found!!!");
        }
        return activeCourses;
    }

    // Find course with ID.
    public Course findCourseById(String courseId){
        for(Course course : courses){
            if(course.getId().equals(courseId)){
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " not found");
    }

    // Set course active
    public void setCourseActive(String courseId) {
        findCourseById(courseId).setActive(true);
    }

    // Set course inactive
    public void setCourseInactive(String courseId) {
        findCourseById(courseId).setActive(false);
    }
}
