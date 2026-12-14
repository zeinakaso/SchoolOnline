package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
       student = new Student("STU001", "John Doe", "john@school.edu", 20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
        assertEquals(20, student.getAge());
    }

@Test
    @DisplayName("Should set and get valid age values")
    public void testValidAge() {
       
        Student minAgeStudent = new Student("STU002", "Ali", "ali@school.edu", 16);
        assertEquals(16, minAgeStudent.getAge());

       
        student.setAge(50);
        assertEquals(50, student.getAge());

       
        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw exception for invalid age values")
    public void testInvalidAge() {
       
        assertThrows(IllegalArgumentException.class, () -> 
            new Student("STU003", "Sara", "sara@school.edu", 15));

        
        assertThrows(IllegalArgumentException.class, () -> 
            new Student("STU004", "Omar", "omar@school.edu", 101));

       
        assertThrows(IllegalArgumentException.class, () -> 
            student.setAge(-5));
    }






@Test
    @DisplayName("Should validate email format and domain")
    public void testEmailValidation() {
       
        Student valid1 = new Student("STU002", "Student One", "student@school.edu", 20);
        Student valid2 = new Student("STU003", "John Doe", "john.doe@school.edu", 21);
        assertTrue(valid1.isValidEmail());
        assertTrue(valid2.isValidEmail());
        
        
        Student invalid1 = new Student("STU004", "Jane", "student@gmail.com", 20);
        Student invalid2 = new Student("STU005", "Mark", "student@school.com", 20);
        Student invalid3 = new Student("STU006", "Bob", "invalid", 20);
        assertFalse(invalid1.isValidEmail());
        assertFalse(invalid2.isValidEmail());
        assertFalse(invalid3.isValidEmail());
    }




    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
        assertTrue(result.contains("20"));
    }
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 22);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 20);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}
