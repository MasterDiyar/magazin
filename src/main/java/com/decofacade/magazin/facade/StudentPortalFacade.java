package com.decofacade.magazin.facade;

import com.decofacade.magazin.base.Course;

import java.util.ArrayList;
import java.util.List;

public class StudentPortalFacade {
    private final List<Course> enrolledCourses = new ArrayList<>();

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
        System.out.println("Enrolled in: " + course.getDescription());
    }

    public void startLearning(Course course) {
        System.out.println("Starting: " + course.getDescription());
        course.getContent();
    }

    public void completeCourse(Course course) {
        System.out.println("Completed: " + course.getDescription());
        System.out.println("Notification sent to student!");
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}
