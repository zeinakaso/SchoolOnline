package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught = new ArrayList<>();

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        setDepartment(department);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be null or empty");
        }
        this.department = department.trim();
    }

    public boolean assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (coursesTaught.contains(course)) {
            return false;
        }
        return coursesTaught.add(course);
    }

    public boolean removeCourse(Course course) {
        if (course == null) {
            return false;
        }
        return coursesTaught.remove(course);
    }

    public List<Course> getCoursesTaught() {
        return Collections.unmodifiableList(coursesTaught);
    }

    @Override
    public String toString() {
        return String.format("Teacher{id='%s', name='%s', email='%s', department='%s', coursesCount=%d}",
                getId(), getName(), getEmail(), department, coursesTaught.size());
    }
}