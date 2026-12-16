package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Compares students by email domain (case-insensitive), then by name ascending.
 */
public class StudentEmailDomainComparator implements Comparator<Student> {

    /**
     * Compares two students by email domain and then by name.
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

        String domain1 = extractDomain(s1.getEmail());
        String domain2 = extractDomain(s2.getEmail());

        int domainComparison = domain1.compareToIgnoreCase(domain2);
        if (domainComparison != 0) {
            return domainComparison;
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

    private String extractDomain(String email) {
        if (email == null) {
            return "";
        }
        int atIndex = email.indexOf('@');
        if (atIndex < 0 || atIndex == email.length() - 1) {
            return "";
        }
        return email.substring(atIndex + 1).trim().toLowerCase();
    }
}