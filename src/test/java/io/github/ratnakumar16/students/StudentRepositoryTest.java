package io.github.ratnakumar16.students;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class StudentRepositoryTest {
    @Test
    void addsFindsFiltersAndRemovesStudents() {
        StudentRepository repo = new StudentRepository();
        repo.add(new Student("S1", "Aarav", "ECE", 8.8));
        repo.add(new Student("S2", "Diya", "CSE", 9.2));
        assertEquals("Aarav", repo.findById("S1").orElseThrow().name());
        assertEquals(1, repo.findByDepartment("ece").size());
        assertEquals(9.0, repo.averageGpa(), 1e-6);
        assertTrue(repo.remove("S1"));
        assertTrue(repo.findById("S1").isEmpty());
    }

    @Test
    void rejectsDuplicateAndInvalidStudent() {
        StudentRepository repo = new StudentRepository();
        repo.add(new Student("S1", "Aarav", "ECE", 8.5));
        assertThrows(IllegalArgumentException.class, () -> repo.add(new Student("S1", "Other", "ECE", 7.0)));
        assertThrows(IllegalArgumentException.class, () -> new Student("S2", "Bad", "ECE", 11.0));
    }

    @Test
    void persistsAndReloadsCsv(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("students.csv");
        StudentRepository repo = new StudentRepository();
        repo.add(new Student("S10", "Kiran", "ECE", 8.25));
        repo.saveToCsv(file);

        StudentRepository loaded = new StudentRepository();
        loaded.loadFromCsv(file);
        assertEquals(1, loaded.listAll().size());
        assertEquals("Kiran", loaded.findById("S10").orElseThrow().name());
        assertEquals(8.25, loaded.findById("S10").orElseThrow().gpa(), 1e-6);
    }
}
