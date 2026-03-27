# LearnTrack

Console-based Student, Course and Enrollment Management System built with Core Java.

## Features
- Student management (add, list, find, deactivate)
- Course management (add, list, find, activate/deactivate)
- Enrollment management (enroll, list, update status)

## Package Structure
- `com.airtribe.learntrack.entity`
- `com.airtribe.learntrack.service`
- `com.airtribe.learntrack.util`
- `com.airtribe.learntrack.exception`
- `com.airtribe.learntrack.ui`

## Compile & Run (PowerShell)

    javac -d out (Get-ChildItem -Recurse -Path .\src -Filter *.java | ForEach-Object { $_.FullName })
    java -cp out com.airtribe.learntrack.ui.Main 

## ClassDiagram
    class Person {
      -String id
      -String firstName
      -String lastName
      -String email
      +getDisplayName() String
    }

    class Student {
      -String batch
      -boolean active
      +getDisplayName() String
    }

    class Trainer {
      -String specialization
      +getDisplayName() String
    }

    class Course {
      -String id
      -String courseName
      -String description
      -int durationInWeeks
      -boolean active
    }

    class Enrollment {
      -String id
      -String studentId
      -String courseId
      -LocalDate enrollmentDate
      -EnrollmentStatus status
    }

    class EnrollmentStatus {
      <<enumeration>>
      ACTIVE
      COMPLETED
      CANCELLED
    }

    class StudentService {
      -List~Student~ students
      +addStudent(...)
      +listStudents() List~Student~
      +listActiveStudents() List~Student~
      +findStudentById(id) Student
      +activateStudent(id)
      +deactivateStudent(id)
    }

    class CourseService {
      -List~Course~ courses
      +addCourse(...)
      +listCourses() List~Course~
      +listActiveCourses() List~Course~
      +findCourseById(id) Course
      +setCourseActive(id)
      +setCourseInactive(id)
    }

    class EnrollmentService {
      -List~Enrollment~ enrollments
      -StudentService studentService
      -CourseService courseService
      +enrollStudent(studentId, courseId) Enrollment
      +listEnrollments() List~Enrollment~
      +findEnrollmentsByStudentId(studentId) List~Enrollment~
      +findEnrollmentById(id) Enrollment
      +markCompleted(enrollmentId)
      +markCancelled(enrollmentId)
    }

    class IdGenerator {
      <<utility>>
      +generateStudentId() String
      +generateCourseId() String
      +generateEnrollmentId() String
      +generateTrainerId() String
    }

    class InputValidator {
      <<utility>>
      +isPresent(value) boolean
      +isValidEmail(email) boolean
      +isPositive(value) boolean
    }

    class EntityNotFoundException
    class InvalidInputException
    class LearnTrackApp
