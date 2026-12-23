package io.github.ratnakumar16.students;

import java.nio.file.Path;
import java.util.Scanner;

public final class StudentCliApp {
    private static final Path DEFAULT_FILE = Path.of("data", "students.csv");

    public static void main(String[] args) throws Exception {
        StudentRepository repo = new StudentRepository();
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Student Management System (Java 21) ===");
        System.out.println("Commands: add <id> <name> <dept> <gpa> | list | find <id> | remove <id> | dept <name> | save | load | exit");
        while (scanner.hasNextLine()) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+");
            try {
                switch (parts[0].toLowerCase()) {
                    case "add" -> {
                        if (parts.length != 5) { System.out.println("Usage: add <id> <name> <dept> <gpa>"); break; }
                        repo.add(new Student(parts[1], parts[2], parts[3], Double.parseDouble(parts[4])));
                        System.out.println("Added student " + parts[1]);
                    }
                    case "list" -> repo.listAll().forEach(System.out::println);
                    case "find" -> System.out.println(parts.length == 2 ? repo.findById(parts[1]).map(Object::toString).orElse("Not found") : "Usage: find <id>");
                    case "remove" -> System.out.println(parts.length == 2 && repo.remove(parts[1]) ? "Removed" : "Not found");
                    case "dept" -> {
                        if (parts.length == 2) repo.findByDepartment(parts[1]).forEach(System.out::println);
                        else System.out.println("Usage: dept <name>");
                    }
                    case "save" -> { repo.saveToCsv(DEFAULT_FILE); System.out.println("Saved to " + DEFAULT_FILE); }
                    case "load" -> { repo.loadFromCsv(DEFAULT_FILE); System.out.println("Loaded " + repo.listAll().size() + " students"); }
                    default -> System.out.println("Unknown command.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}
