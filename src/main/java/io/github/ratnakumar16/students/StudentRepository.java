package io.github.ratnakumar16.students;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public final class StudentRepository {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void add(Student student) {
        Objects.requireNonNull(student, "student must not be null");
        if (students.putIfAbsent(student.id(), student) != null) {
            throw new IllegalArgumentException("Duplicate student ID: " + student.id());
        }
    }

    public Optional<Student> findById(String id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(students.get(id.trim()));
    }

    public boolean remove(String id) {
        return id != null && students.remove(id.trim()) != null;
    }

    public List<Student> findByDepartment(String department) {
        if (department == null || department.isBlank()) return List.of();
        return students.values().stream()
                .filter(s -> s.department().equalsIgnoreCase(department.trim()))
                .toList();
    }

    public List<Student> listAll() {
        return List.copyOf(students.values());
    }

    public double averageGpa() {
        return students.values().stream().mapToDouble(Student::gpa).average().orElse(0.0);
    }

    public void saveToCsv(Path path) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        List<String> lines = new ArrayList<>();
        lines.add("id,name,department,gpa");
        for (Student s : students.values()) {
            lines.add(String.join(",", escape(s.id()), escape(s.name()), escape(s.department()), String.valueOf(s.gpa())));
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public void loadFromCsv(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        students.clear();
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",", -1);
            if (parts.length != 4) throw new IOException("Malformed CSV line " + (i + 1));
            add(new Student(parts[0], parts[1], parts[2], Double.parseDouble(parts[3])));
        }
    }

    private static String escape(String value) {
        if (value.contains(",") || value.contains("\n")) {
            throw new IllegalArgumentException("CSV fields cannot contain commas or newlines");
        }
        return value;
    }
}
