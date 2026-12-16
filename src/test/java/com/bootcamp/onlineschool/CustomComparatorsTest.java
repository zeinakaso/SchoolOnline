package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.comparator.StudentEmailDomainComparator;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Exercise 8: Custom Comparators Tests")
public class CustomComparatorsTest {

    private StudentRegistry registry;
    private Student sZara;
    private Student sAli;
    private Student sMona;
    private Student sOmar;

    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        sZara = new Student("STU001", "zara", "zara@school.edu", 3.8, 19);
        sAli = new Student("STU002", "Ali", "ali@school.edu", 3.8, 20);
        sMona = new Student("STU003", "Mona", "mona@school.edu", 3.5, 21);
        sOmar = new Student("STU004", "Omar", "omar@school.edu", 3.9, 22);
    }

    @Test
    @DisplayName("Should sort students by name case-insensitively")
    public void testStudentNameComparator() {
        registry.addStudent(sZara);
        registry.addStudent(sAli);
        registry.addStudent(sMona);

        List<Student> sorted = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals(List.of(sAli, sMona, sZara), sorted);
    }

    @Test
    @DisplayName("Should sort by GPA descending then name ascending on tie")
    public void testStudentGpaNameComparatorWithTie() {
        registry.addStudent(sZara);
        registry.addStudent(sAli);
        registry.addStudent(sMona);
        registry.addStudent(sOmar);

        List<Student> sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals(List.of(sOmar, sAli, sZara, sMona), sorted);
    }

    @Test
    @DisplayName("Should sort by email domain then name")
    public void testStudentEmailDomainComparator() {
        Student d1 = new Student("STU010", "Basim", "basim@zmail.com", 3.0, 19);
        Student d2 = new Student("STU011", "Aya", "aya@amail.com", 3.2, 20);
        Student d3 = new Student("STU012", "Karim", "karim@amail.com", 3.1, 21);

        List<Student> list = Arrays.asList(d1, d2, d3);
        list.sort(new StudentEmailDomainComparator());
        assertEquals(List.of(d2, d3, d1), list);
    }

    @Test
    @DisplayName("Should handle empty lists, single element, and null values")
    public void testEdgeCasesAndNulls() {
        StudentRegistry emptyRegistry = new StudentRegistry();
        assertTrue(emptyRegistry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());

        registry.addStudent(sMona);
        assertEquals(List.of(sMona), registry.getAllStudentsSorted(new StudentGpaNameComparator()));

        List<Student> withNulls = Arrays.asList(sZara, null, sAli);
        assertDoesNotThrow(() -> Collections.sort(withNulls, new StudentNameComparator()));
        assertDoesNotThrow(() -> Collections.sort(withNulls, new StudentGpaNameComparator()));
        assertDoesNotThrow(() -> Collections.sort(withNulls, new StudentEmailDomainComparator()));
    }
}