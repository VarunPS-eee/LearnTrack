package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IDGenerator;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public Course addCourse(String name, String description, int duration) {
        String id = IDGenerator.getNextCourseId();
        Course course = new Course(id, name, description, duration);
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course findCourseById(String id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    public void toggleCourseStatus(String id, boolean status) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setActive(status);
    }
}