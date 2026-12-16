package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;

    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }

    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
    }

    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }

    /**
     * Find a student by email (case-insensitive)
     */
    public Student findStudentByEmail(String email) {
        if (email == null) {
            return null;
        }
        return students.stream()
                .filter(s -> s.getEmail() != null && s.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Find students with GPA within [min, max] inclusive
     */
    public List<Student> findStudentsByGpaRange(double min, double max) {
        if (min > max) {
            return List.of();
        }
        return students.stream()
                .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Find students whose email matches the given domain (case-insensitive)
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || domain.trim().isEmpty()) {
            return List.of();
        }
        String normalizedDomain = domain.trim().toLowerCase();
        if (!normalizedDomain.startsWith("@")) {
            normalizedDomain = "@" + normalizedDomain;
        }
        final String targetDomain = normalizedDomain;

        return students.stream()
                .filter(s -> s.getEmail() != null && s.getEmail().toLowerCase().endsWith(targetDomain))
                .collect(Collectors.toList());
    }

    /**
     * Returns all students sorted using the provided comparator.
     *
     * @param comparator custom comparator for sorting students
     * @return sorted list of students
     */
    public List<Student> getAllStudentsSorted(Comparator<Student> comparator) {
        if (comparator == null) {
            return new ArrayList<>(students);
        }
        return students.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }



    /**
     * Returns GPA distribution counts across letter grade brackets ("A" through "F").
     *
     * @return map of grade bracket to student count
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Integer> distribution = new LinkedHashMap<>();
        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);

        if (students.isEmpty()) {
            return distribution;
        }

        for (Student student : students) {
            if (student == null) {
                continue;
            }
            String bracket = mapGpaToBracket(student.getGpa());
            distribution.computeIfPresent(bracket, (key, count) -> count + 1);
        }

        return distribution;
    }

    private String mapGpaToBracket(double gpa) {
        if (gpa >= 3.7) {
            return "A";
        } else if (gpa >= 2.7) {
            return "B";
        } else if (gpa >= 1.7) {
            return "C";
        } else if (gpa >= 1.0) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Returns top N students ordered by GPA descending, then name ascending on ties.
     *
     * @param n number of top students to return
     * @return list of top students
     */
    public List<Student> getTopStudents(int n) {
        if (n <= 0 || students.isEmpty()) {
            return List.of();
        }

        Comparator<Student> byGpaDescThenNameAsc = Comparator
                .comparingDouble(Student::getGpa).reversed()
                .thenComparing(s -> s.getName() == null ? "" : s.getName(), String.CASE_INSENSITIVE_ORDER);

        return students.stream()
                .filter(s -> s != null)
                .sorted(byGpaDescThenNameAsc)
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Returns students whose GPA is at or above the given percentile threshold (0 to 100).
     *
     * @param percentile percentile value between 0 and 100 inclusive
     * @return list of students at or above the percentile threshold
     * @throws IllegalArgumentException if percentile is outside [0, 100]
     */
    public List<Student> getStudentsByGpaPercentile(double percentile) {
        if (percentile < 0.0 || percentile > 100.0) {
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }
        if (students.isEmpty()) {
            return List.of();
        }

        List<Double> sortedGpas = students.stream()
                .filter(s -> s != null)
                .map(Student::getGpa)
                .sorted()
                .collect(Collectors.toList());

        if (sortedGpas.isEmpty()) {
            return List.of();
        }

        double threshold;
        if (percentile == 0.0) {
            threshold = sortedGpas.get(0);
        } else if (percentile == 100.0) {
            threshold = sortedGpas.get(sortedGpas.size() - 1);
        } else {
            int index = (int) Math.ceil((percentile / 100.0) * sortedGpas.size()) - 1;
            index = Math.max(0, Math.min(index, sortedGpas.size() - 1));
            threshold = sortedGpas.get(index);
        }

        final double finalThreshold = threshold;
        return students.stream()
                .filter(s -> s != null && s.getGpa() >= finalThreshold)
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }

    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }

    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }

    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }

    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }
}
