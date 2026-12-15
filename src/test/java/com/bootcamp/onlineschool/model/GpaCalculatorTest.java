package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student GPA Calculator Tests")
public class GpaCalculatorTest {

    private Student student;
    private Course course4Credits;
    private Course course3Credits;
    private Course course2Credits;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "Omar Ali", "omar@school.edu", 0.0, 21);
        course4Credits = new Course("CS201", "Algorithms", 4);
        course3Credits = new Course("DB202", "Databases", 3);
        course2Credits = new Course("WEB203", "Web Basics", 2);
    }

    @Test
    @DisplayName("Should calculate perfect 4.0 GPA for all A grades and update student GPA")
    public void testPerfectGpa() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(course4Credits, "A");
        grades.put(course3Credits, "A");

        double result = student.calculateGpa(grades);

        assertEquals(4.0, result, 0.0001);
        assertEquals(4.0, student.getGpa(), 0.0001);
    }

    @Test
    @DisplayName("Should calculate weighted GPA for mixed grades and different credits")
    public void testMixedGradesAndDifferentCredits() {
        Map<Course, String> grades = new HashMap<>();

        grades.put(course4Credits, "B");
        grades.put(course3Credits, "C");
        grades.put(course2Credits, "A");

        double expected = 26.0 / 9.0;
        double result = student.calculateGpa(grades);

        assertEquals(expected, result, 0.0001);
        assertEquals(expected, student.getGpa(), 0.0001);
    }

    @Test
    @DisplayName("Should handle invalid grades gracefully")
    public void testInvalidGrades() {
        Map<Course, String> grades = new HashMap<>();
        grades.put(course4Credits, "A");
        grades.put(course3Credits, "INVALID");
        grades.put(course2Credits, "Z");

        double result = student.calculateGpa(grades);

        assertEquals(4.0, result, 0.0001);
        assertEquals(4.0, student.getGpa(), 0.0001);
    }

    @Test
    @DisplayName("Should handle empty or null grade map and set GPA to 0.0")
    public void testEmptyGradeMap() {
        student.setGpa(3.5);
        Map<Course, String> emptyGrades = new HashMap<>();

        double result = student.calculateGpa(emptyGrades);

        assertEquals(0.0, result, 0.0001);
        assertEquals(0.0, student.getGpa(), 0.0001);
        assertEquals(0.0, student.calculateGpa(null), 0.0001);
    }
}