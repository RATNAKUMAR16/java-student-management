import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class StudentRegistry {
    public record Student(String id, String name) { }
    private final Map<String, Student> students = new LinkedHashMap<>();
    public void add(String id, String name) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("ID and name are required");
        if (students.putIfAbsent(id.trim(), new Student(id.trim(), name.trim())) != null) throw new IllegalArgumentException("duplicate ID");
    }
    public Optional<Student> find(String id) { return Optional.ofNullable(students.get(id)); }
    public boolean remove(String id) { return students.remove(id) != null; }
    public int size() { return students.size(); }
}
