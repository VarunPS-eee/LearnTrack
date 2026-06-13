package com.airtribe.learntrack.util;

public class IDGenerator {
    private static int studentCounter = 1000;
    private static int courseCounter = 500;
    private static int enrollmentCounter = 8000;

    public static String getNextStudentId() {
        return "STU" + (++studentCounter);
    }

    public static String getNextCourseId() {
        return "CRS" + (++courseCounter);
    }

    public static String getNextEnrollmentId() {
        return "ENR" + (++enrollmentCounter);
    }
}