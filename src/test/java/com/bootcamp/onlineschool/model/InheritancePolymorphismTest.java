package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("User Inheritance and Polymorphism Tests")
public class InheritancePolymorphismTest {

    private Student student;
    private Teacher teacher;
    private Course course1;
    private Course course2;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "Salma Mansour", "salma@school.edu", 3.6, 19);
        teacher = new Teacher("TCH001", "Dr. Tariq Haddad", "tariq@school.edu", "Computer Science");
        course1 = new Course("CS301", "Operating Systems", 3);
        course2 = new Course("CS302", "Networks", 4);
    }

    @Test
    @DisplayName("Should demonstrate polymorphism through User reference and getRole()")
    public void testUserPolymorphism() {
        List<User> users = List.of(student, teacher);

        assertEquals(2, users.size());
        assertEquals("Student", users.get(0).getRole());
        assertEquals("Teacher", users.get(1).getRole());
        assertEquals("STU001", users.get(0).getId());
        assertEquals("TCH001", users.get(1).getId());
    }

    @Test
    @DisplayName("Should assign and remove courses for a Teacher")
    public void testTeacherCoursesManagement() {
        assertEquals("Computer Science", teacher.getDepartment());
        assertTrue(teacher.getCoursesTaught().isEmpty());

        assertTrue(teacher.assignCourse(course1));
        assertTrue(teacher.assignCourse(course2));
        assertFalse(teacher.assignCourse(course1)); // منع التكرار
        assertEquals(2, teacher.getCoursesTaught().size());

        assertTrue(teacher.removeCourse(course1));
        assertEquals(1, teacher.getCoursesTaught().size());
        assertFalse(teacher.removeCourse(course1));
        assertFalse(teacher.removeCourse(null));
    }

    @Test
    @DisplayName("Should preserve Student inheritance and specific functionality")
    public void testStudentInheritance() {
        assertInstanceOf(User.class, student);
        assertTrue(student.enrollCourse(course1));
        assertEquals(3, student.getTotalCredits());
    }
}