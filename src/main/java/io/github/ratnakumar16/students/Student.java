package io.github.ratnakumar16.students;

public record Student(String id, String name, String department, double gpa) {
    public Student {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Student ID is required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Student name is required");
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department is required");
        if (!Double.isFinite(gpa) || gpa < 0.0 || gpa > 10.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 10.0");
        }
        id = id.trim();
        name = name.trim();
        department = department.trim();
    }
}
