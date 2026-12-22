# Java Student Management

A Java 17 in-memory student registry supporting add, find, and removal.

## Objective
Practice encapsulation, maps, validation, and simple record operations.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
Student IDs are unique keys; names must be non-blank. Data is intentionally in-memory and is not persisted.

## Implementation
`src/StudentRegistry.java` contains domain operations; `src/Main.java` demonstrates them; `tests/SmokeTest.java` checks expected behavior.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`; example app: `java -cp out Main`.

## Circuit Diagram
Not applicable: software application.

## Results and Output
Smoke-test records are synthetic examples only.

## Applications
Learning Java collections and student-record workflows.

## Future Improvements
Add CSV persistence and command-line input.
