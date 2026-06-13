package com.airtribe.learntrack.entity;

public class Enrollment {
    private String id;
    private String studentId;
    private String courseId;
    private String enrollmentDate;
    private String status; // "ACTIVE", "COMPLETED", "CANCELLED"

    public Enrollment(String id, String studentId, String courseId, String enrollmentDate) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = "ACTIVE";
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public String getEnrollmentDate() { return enrollmentDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}