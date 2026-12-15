package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Student class demonstrating:
 * - Inheritance from User
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 */
public class Student extends User {
    private double gpa;
    private int age;
    private List<Course> enrolledCourses = new ArrayList<>();

    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        this.gpa = 0.0;
        setAge(age);
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        setGpa(gpa);
        setAge(age);
    }

    public Student(String studentId, String name, String email) {
        this(studentId, name, email, 18);
    }

    public Student(String studentId, String name, String email, double gpa) {
        this(studentId, name, email, gpa, 18);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    // Getters and Setters delegating id/name/email to User
    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }

    public boolean enrollCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (enrolledCourses.contains(course)) {
            return false;
        }
        return enrolledCourses.add(course);
    }

    public boolean dropCourse(Course course) {
        if (course == null) {
            return false;
        }
        return enrolledCourses.remove(course);
    }

    public int getTotalCredits() {
        int total = 0;
        for (Course course : enrolledCourses) {
            total += course.getCredits();
        }
        return total;
    }

    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    public double calculateGpa(Map<Course, String> grades) {
        if (grades == null || grades.isEmpty()) {
            this.gpa = 0.0;
            return this.gpa;
        }

        double totalWeightedPoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String gradeStr = entry.getValue();

            if (course == null || course.getCredits() <= 0 || gradeStr == null) {
                continue;
            }

            Double gradePoints = mapGradeToPoints(gradeStr.trim().toUpperCase());
            if (gradePoints == null) {
                continue;
            }

            int credits = course.getCredits();
            totalWeightedPoints += gradePoints * credits;
            totalCredits += credits;
        }

        if (totalCredits == 0) {
            this.gpa = 0.0;
            return this.gpa;
        }

        this.gpa = totalWeightedPoints / totalCredits;
        return this.gpa;
    }

    private Double mapGradeToPoints(String grade) {
        return switch (grade) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            case "F" -> 0.0;
            default -> null;
        };
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}",
                getId(), getName(), getEmail(), gpa, age);
    }
}