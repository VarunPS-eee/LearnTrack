package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IDGenerator;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    public Enrollment enrollStudent(String studentId, String courseId, String date) {
        String id = IDGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, date);
        enrollments.add(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsForStudent(String studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equalsIgnoreCase(studentId)) {
                result.add(e);
            }
        }
        return result;
    }

    public void updateStatus(String studentId, String courseId, String newStatus) throws EntityNotFoundException {
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equalsIgnoreCase(studentId) && e.getCourseId().equalsIgnoreCase(courseId)) {
                e.setStatus(newStatus.toUpperCase());
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment mapping not found for Student ID: " + studentId + " and Course ID: " + courseId);
    }
}