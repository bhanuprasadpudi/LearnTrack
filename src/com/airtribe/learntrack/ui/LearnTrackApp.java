package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LearnTrackApp {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        boolean running = true;
        while (running){
            printMainMenu();
            int choice = readInt("Enter option: ");
            //catching all exceptions from all service classes and print the message.
            try {
                switch (choice){
                    case 1:
                        handleStudentMenu(studentService);
                        break;
                    case 2:
                        handleCourseMenu(courseService);
                        break;
                    case 3:
                        handleEnrollmentMenu(enrollmentService);
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }catch (EntityNotFoundException | InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }catch (Exception e){
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }

        }
        sc.close();
        System.out.println("Exiting Learn Track. Goodbye!");
    }

    // taking menu choice input from user and parse to integer
    private static int readInt(String prompt){
        while (true){
            try{
                System.out.println(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readLine(String prompt){
        System.out.println(prompt);
        return sc.nextLine();
    }

    private static void printMainMenu(){
        System.out.println("=== Learn Track ===");
        System.out.println("1 - Manage Students");
        System.out.println("2 - Manage Courses");
        System.out.println("3 - Manage Enrollments");
        System.out.println("0 - Exit");
    }

    private static void printStudentMenu(){
        System.out.println("--- Student Management ---");
        System.out.println("1 - Add student");
        System.out.println("2 - View all students");
        System.out.println("3 - View all active students");
        System.out.println("4 - Find student by ID");
        System.out.println("5 - Make a student Active");
        System.out.println("6 - Deactivate student");
        System.out.println("0 - Go to Main Menu");
    }
    private static void handleStudentMenu(StudentService studentService){
        boolean inStudentMenu = true;
        while(inStudentMenu){
            printStudentMenu();
            int choice = readInt("Enter option: ");

            switch (choice){
                case 1:
                    String firstName = readLine("Enter first name: ");
                    String lastName = readLine("Enter last name: ");
                    String email = readLine("Enter email(optional): ");
                    String batch = readLine("Enter batch: ");
                    if(email.trim().isEmpty()){
                        System.out.println("Added: " +studentService.addStudent(firstName, lastName, batch));
                    } else {
                        System.out.println("Added: " +studentService.addStudent(firstName, lastName, email, batch));
                    }
                    break;
                case 2:
                    for(Student s : studentService.listStudents()){
                        System.out.println(s);
                    }
                    break;
                case 3:
                    for(Student s : studentService.listActiveStudents()) {
                        System.out.println(s);
                    }
                    break;
                case 4:
                    String studentId = readLine("Enter student ID: ");
                    System.out.println(studentService.findStudentById(studentId));
                    break;
                case 5:
                    String id = readLine("Enter student ID to activate: ");
                    studentService.activateStudent(id);
                    System.out.println("Student with ID " + id + " has been active.");
                    break;
                case 6:
                    String sId = readLine("Enter student ID to deactivate: ");
                    studentService.deactivateStudent(sId);
                    System.out.println("Student with ID " + sId + " has been deactivated.");
                    break;
                case 0:
                    inStudentMenu = false;
                    break;
                default:
                    System.out.println("Invalid option. Returning to main menu.");
            }
        }

    }

    private static void printCourseMenu(){
        System.out.println("--- Course Management ---");
        System.out.println("1 - Add course");
        System.out.println("2 - View all courses");
        System.out.println("3 - View all active courses");
        System.out.println("4 - Find course by ID");
        System.out.println("5 - Make a course Active");
        System.out.println("6 - Deactivate course");
        System.out.println("0 - Go to Main Menu");
    }
    private static void handleCourseMenu(CourseService courseService){

        boolean inCourseMenu = true;
        while(inCourseMenu){
            printCourseMenu();
            int choice = readInt("Enter option: ");

            switch (choice){
                case 1:
                    String courseName = readLine("Enter course name: ");
                    String description = readLine("Enter course description: ");
                    int duration = readInt("Enter course duration in weeks: ");
                    System.out.println("Added: "+courseService.addCourse(courseName, description, duration));
                    break;
                case 2:
                    for(Course c : courseService.listCourses()){
                        System.out.println(c);
                    }
                    break;
                case 3:
                    for (Course c : courseService.listActiveCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 4:
                    String courseId = readLine("Enter course ID: ");
                    System.out.println(courseService.findCourseById(courseId));
                    break;
                case 5:
                    String id = readLine("Enter course ID to activate: ");
                    courseService.setCourseActive(id);
                    System.out.println("Course with ID " + id + " has been active.");
                    break;
                case 6:
                    String cId = readLine("Enter course ID to deactivate: ");
                    courseService.setCourseInactive(cId);
                    System.out.println("Course with ID " + cId + " has been deactivated.");
                    break;
                case 0:
                    inCourseMenu = false;
                    break;
                default:
                    System.out.println("Invalid option. Returning to main menu.");
            }
        }
    }

    private static void printEnrollmentMenu(){
        System.out.println("--- Enrollment Management ---");
        System.out.println("1 - Enroll student in course");
        System.out.println("2 - View all enrollments");
        System.out.println("3 - View enrollments by student ID");
        System.out.println("4 - Mark enrollment as completed");
        System.out.println("5 - Mark enrollment as cancelled");
        System.out.println("0 - Go to Main Menu");
    }

    private static void handleEnrollmentMenu(EnrollmentService enrollmentService){
        boolean inEnrollmentMenu = true;
        while(inEnrollmentMenu){
            printEnrollmentMenu();
            int choice = readInt("Enter option: ");

            switch (choice){
                case 1:
                    String studentId = readLine("Enter student ID: ");
                    String courseId = readLine("Enter course ID: ");
                    System.out.println("Created: "+enrollmentService.enrollStudent(studentId, courseId));
                    break;
                case 2:
                    for (var e : enrollmentService.listEnrollments()) {
                        System.out.println(e);
                    }
                    break;
                case 3:
                    String sId = readLine("Enter student ID: ");
                    for (var e : enrollmentService.findEnrollmentsByStudentId(sId)) {
                        System.out.println(e);
                    }
                    break;
                case 4:
                    String enrollmentId = readLine("Enter enrollment ID to mark as completed: ");
                    enrollmentService.markCompleted(enrollmentId);
                    System.out.println("Enrollment with ID " + enrollmentId + " has been marked as completed.");
                    break;
                case 5:
                    String eId = readLine("Enter enrollment ID to mark as cancelled: ");
                    enrollmentService.markCancelled(eId);
                    System.out.println("Enrollment with ID " + eId + " has been marked as cancelled.");
                    break;
                case 0:
                    inEnrollmentMenu = false;
                    break;
                default:
                    System.out.println("Invalid option. Returning to main menu.");
            }
        }

    }
}