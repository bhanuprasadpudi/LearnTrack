package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    /* Business logic for Student is in this StudentService class.
    For example, we can have methods like:
    - Add Student,
    - list students,
    - find student,
    - deactivate student, etc.
     */

    // We'll add the student to a list for this example, instead of database.
    private final List<Student> students = new ArrayList<>();

    //Add student method with all parameters.
    public Student addStudent(String firstName, String lastName, String email, String batch){
        if(!InputValidator.isPresent(firstName) || !InputValidator.isPresent(lastName) || !InputValidator.isPresent(batch)){
            throw new InvalidInputException("First name, Last name and Batch is required");
        }
        if (!InputValidator.isValidEmail(email)){
            throw new InvalidInputException("Invalid Email format");
        }

        Student student = new Student(IdGenerator.generateStudentId(), firstName, lastName, email, batch, true);
        students.add(student);
        return student;
    }

    //Overloaded add student method without email (Method Overloading - Polymorphism (static polymorphism)).
    public Student addStudent(String firstName, String lastName, String batch){
        if(!InputValidator.isPresent(firstName) || !InputValidator.isPresent(lastName) || !InputValidator.isPresent(batch)){
            throw new InvalidInputException("First name, Last name and Batch is required");
        }

        Student student = new Student(IdGenerator.generateStudentId(), firstName, lastName, batch, true);
        students.add(student);
        return student;
    }

    // List all students
    public List<Student> listStudents() {
        if(students.isEmpty()){
            throw new EntityNotFoundException("No students found!!!");
        }
        return students;
    }

    // List all active students
    public List<Student> listActiveStudents(){
        List<Student> active = new ArrayList<>();
        for (Student s: students){
            if(s.isActive()){
                active.add(s);
            }
        }
        if (active.isEmpty()){
            throw new EntityNotFoundException("No active students found!!!");
        }
        return active;
    }

    // Find student by ID
    public Student findStudentById(String id){
        for (Student s: students){
            if(s.getId().equals(id)){
                return s;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found");
    }

    //Set student as Active
    public void activateStudent(String id){
        findStudentById(id).setActive(true);
    }

    // Deactivate a student
    public void deactivateStudent(String id){
        findStudentById(id).setActive(false);
    }
}
