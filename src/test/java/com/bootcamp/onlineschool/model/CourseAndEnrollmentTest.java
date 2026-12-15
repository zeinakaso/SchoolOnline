package com.bootcamp.onlineschool.model;

// import com.bootcamp.onlineschool.model.Course;
// import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course and Student Enrollment Tests")
public class CourseAndEnrollmentTest {
    private Student student;
    private Course mathCourse;
    private Course csCourse;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "Layla Hassan", "layla@school.edu", 3.7, 20);
        mathCourse = new Course("MATH101", "Calculus I", 4);
        csCourse = new Course("CS102", "Data Structures", 3);
    }

    @Test
    @DisplayName("Should create a valid Course and validate invalid inputs")
    public void testCourseCreationAndValidation() {
        assertEquals("MATH101", mathCourse.getCourseId());
        assertEquals("Calculus I", mathCourse.getName());
        assertEquals(4, mathCourse.getCredits());

        assertThrows(IllegalArgumentException.class, () -> new Course("", "Physics", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("PHY101", "", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("PHY101", "Physics", 0));
        assertThrows(IllegalArgumentException.class, () -> new Course("PHY101", "Physics", -2));
    }

    @Test
    @DisplayName("Should enroll courses, prevent duplicates, and calculate total credits")
    public void testEnrollAndTotalCredits() {
        assertEquals(0, student.getTotalCredits());

        assertTrue(student.enrollCourse(mathCourse));
        assertTrue(student.enrollCourse(csCourse));
        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());

        Course duplicateMath = new Course("MATH101", "Calculus I", 4);
        assertFalse(student.enrollCourse(duplicateMath));
        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());

        assertThrows(IllegalArgumentException.class, () -> student.enrollCourse(null));
    }

    @Test
    @DisplayName("Should drop enrolled courses and update total credits")
    public void testDropCourse() {
        student.enrollCourse(mathCourse);
        student.enrollCourse(csCourse);
        assertEquals(7, student.getTotalCredits());

        assertTrue(student.dropCourse(mathCourse));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());

        assertFalse(student.dropCourse(mathCourse));
        assertFalse(student.dropCourse(null));
        assertEquals(3, student.getTotalCredits());
    }

}
