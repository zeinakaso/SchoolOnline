package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Exercise 9: Registry Statistics Tests")
public class RegistryStatisticsTest {

    private StudentRegistry registry;
    private Student sA;
    private Student sB;
    private Student sC;
    private Student sD;
    private Student sF;

    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        sA = new Student("STU001", "Amina", "amina@school.edu", 3.9, 20);
        sB = new Student("STU002", "Bilal", "bilal@school.edu", 3.2, 21);
        sC = new Student("STU003", "Celine", "celine@school.edu", 2.2, 19);
        sD = new Student("STU004", "Dania", "dania@school.edu", 1.4, 22);
        sF = new Student("STU005", "Fadi", "fadi@school.edu", 0.5, 18);
    }

    @Test
    @DisplayName("Should compute accurate GPA distribution across all brackets")
    public void testGpaDistribution() {
        registry.addStudent(sA);
        registry.addStudent(sB);
        registry.addStudent(sC);
        registry.addStudent(sD);
        registry.addStudent(sF);

        Map<String, Integer> dist = registry.getGpaDistribution();
        assertEquals(1, dist.get("A"));
        assertEquals(1, dist.get("B"));
        assertEquals(1, dist.get("C"));
        assertEquals(1, dist.get("D"));
        assertEquals(1, dist.get("F"));
    }

    @Test
    @DisplayName("Should handle top N with ties, N greater than size, and N = 0")
    public void testGetTopStudents() {
        Student tie1 = new Student("STU010", "Zaid", "zaid@school.edu", 3.8, 20);
        Student tie2 = new Student("STU011", "Adam", "adam@school.edu", 3.8, 21);
        registry.addStudent(tie1);
        registry.addStudent(tie2);
        registry.addStudent(sC);

        assertEquals(List.of(tie2, tie1), registry.getTopStudents(2));
        assertEquals(3, registry.getTopStudents(10).size());
        assertTrue(registry.getTopStudents(0).isEmpty());
        assertTrue(registry.getTopStudents(-2).isEmpty());
    }

    @Test
    @DisplayName("Should calculate 0th, 50th, and 100th GPA percentiles")
    public void testGetStudentsByGpaPercentile() {
        registry.addStudent(sA); // 3.9
        registry.addStudent(sB); // 3.2
        registry.addStudent(sC); // 2.2
        registry.addStudent(sD); // 1.4

        assertEquals(4, registry.getStudentsByGpaPercentile(0.0).size());
        assertEquals(List.of(sA), registry.getStudentsByGpaPercentile(100.0));

        List<Student> p50 = registry.getStudentsByGpaPercentile(50.0);
        assertFalse(p50.isEmpty());
        assertTrue(p50.contains(sA));
    }

    @Test
    @DisplayName("Should handle empty registry, single student, and invalid percentile")
    public void testEdgeCases() {
        StudentRegistry empty = new StudentRegistry();
        Map<String, Integer> emptyDist = empty.getGpaDistribution();
        assertEquals(0, emptyDist.get("A"));
        assertEquals(0, emptyDist.get("F"));
        assertTrue(empty.getTopStudents(3).isEmpty());
        assertTrue(empty.getStudentsByGpaPercentile(50.0).isEmpty());

        empty.addStudent(sB);
        assertEquals(List.of(sB), empty.getStudentsByGpaPercentile(50.0));

        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(-5.0));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(105.0));
    }
}