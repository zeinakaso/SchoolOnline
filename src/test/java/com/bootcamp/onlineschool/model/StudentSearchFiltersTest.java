package com.bootcamp.onlineschool.model;

import com.bootcamp.onlineschool.StudentRegistry;
// import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StudentRegistry Search Filters Tests")

public class StudentSearchFiltersTest {
    private StudentRegistry registry;
    private Student s1;
    private Student s2;
    private Student s3;

    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        s1 = new Student("STU001", "Noor Ahmad", "noor@school.edu", 2.5, 19);
        s2 = new Student("STU002", "Rami Karam", "rami@school.edu", 3.2, 20);
        s3 = new Student("STU003", "Dana Saleh", "dana@school.edu", 3.9, 21);

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
    }

    @Test
    @DisplayName("Should find students within inclusive GPA range")
    public void testFindStudentsByGpaRangeInclusive() {
        List<Student> result = registry.findStudentsByGpaRange(2.5, 3.2);
        assertEquals(2, result.size());
        assertTrue(result.contains(s1));
        assertTrue(result.contains(s2));
    }

    @Test
    @DisplayName("Should return all students when range covers everyone")
    public void testFindStudentsByGpaRangeAllMatch() {
        List<Student> result = registry.findStudentsByGpaRange(0.0, 4.0);
        assertEquals(3, result.size());
    }

    @Test
    @DisplayName("Should return empty list when no students match GPA range")
    public void testFindStudentsByGpaRangeNoMatch() {
        List<Student> result = registry.findStudentsByGpaRange(1.0, 2.0);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should handle min greater than max and empty registry")
    public void testGpaRangeEdgeCases() {
        assertTrue(registry.findStudentsByGpaRange(3.8, 2.5).isEmpty());

        StudentRegistry emptyRegistry = new StudentRegistry();
        assertTrue(emptyRegistry.findStudentsByGpaRange(0.0, 4.0).isEmpty());
    }

    @Test
    @DisplayName("Should find students by email domain case-insensitively")
    public void testFindStudentsByEmailDomain() {
        assertEquals(3, registry.findStudentsByEmailDomain("school.edu").size());
        assertEquals(3, registry.findStudentsByEmailDomain("@SCHOOL.EDU").size());
        assertTrue(registry.findStudentsByEmailDomain("gmail.com").isEmpty());
    }

    @Test
    @DisplayName("Should handle null domain and empty registry gracefully")
    public void testEmailDomainEdgeCases() {
        assertTrue(registry.findStudentsByEmailDomain(null).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("   ").isEmpty());

        StudentRegistry emptyRegistry = new StudentRegistry();
        assertTrue(emptyRegistry.findStudentsByEmailDomain("school.edu").isEmpty());
    }
}
