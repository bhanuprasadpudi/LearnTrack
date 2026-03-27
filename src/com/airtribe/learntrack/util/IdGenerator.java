package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 1000;
    private static int enrollmentIdCounter = 1000;
    private static int trainerCounter = 1000;
    //Use of static variables/methods to generate ID for students, course, trainer, enrollment.

    public static String generateStudentId() {
        return "S" + ++studentIdCounter;
    }

    public static String generateCourseId() {
        return "C" + ++courseIdCounter;
    }

    public static String generateEnrollmentId() {
        return "E" + ++enrollmentIdCounter;
    }

    public static String generateTrainerId() {
        return "T" + ++trainerCounter;
    }
}
