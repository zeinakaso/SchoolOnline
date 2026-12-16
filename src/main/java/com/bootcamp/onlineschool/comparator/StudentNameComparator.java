package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Compares students by name case-insensitively.
 */
public class StudentNameComparator implements Comparator<Student> {

    /**
     * Compares two students by their name ignoring case differences.
     *
     * @param s1 first student
     * @param s2 second student
     * @return comparison result
     */
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) {
            return 0;
        }
        if (s1 == null) {
            return 1;
        }
        if (s2 == null) {
            return -1;
        }

        String name1 = s1.getName();
        String name2 = s2.getName();

        if (name1 == null && name2 == null) {
            return 0;
        }
        if (name1 == null) {
            return 1;
        }
        if (name2 == null) {
            return -1;
        }

        return name1.compareToIgnoreCase(name2);
    }
}