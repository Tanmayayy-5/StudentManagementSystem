import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner;

    public StudentService(Scanner scanner) {
        this.scanner = scanner;
    }

    public void addStudent() {
        System.out.println("\n--- Add Student ---");

        int id = readPositiveInt("Enter student ID: ");
        if (findStudentById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        String name = readNonEmptyString("Enter student name: ");
        int age = readPositiveInt("Enter student age: ");
        String course = readNonEmptyString("Enter course: ");
        double marks = readMarks("Enter marks: ");

        Student student = new Student(id, name, age, course, marks);
        students.add(student);

        System.out.println("Student added successfully.");
    }

    public void viewStudents() {
        System.out.println("\n--- All Students ---");

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-8s %-20s %-6s %-15s %-8s%n", "ID", "Name", "Age", "Course", "Marks");
        System.out.println("------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf(
                    "%-8d %-20s %-6d %-15s %-8.2f%n",
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getCourse(),
                    student.getMarks()
            );
        }
    }

    public void searchStudentById() {
        System.out.println("\n--- Search Student ---");

        int id = readPositiveInt("Enter student ID to search: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("\nStudent details:");
            System.out.println(student);
        }
    }

    public void updateStudent() {
        System.out.println("\n--- Update Student ---");

        int id = readPositiveInt("Enter student ID to update: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current student details:");
        System.out.println(student);

        String name = readNonEmptyString("Enter new name: ");
        int age = readPositiveInt("Enter new age: ");
        String course = readNonEmptyString("Enter new course: ");
        double marks = readMarks("Enter new marks: ");

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        System.out.println("Student updated successfully.");
    }

    public void deleteStudent() {
        System.out.println("\n--- Delete Student ---");

        int id = readPositiveInt("Enter student ID to delete: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student details:");
        System.out.println(student);

        String confirmation = readNonEmptyString("Are you sure you want to delete this student? (yes/no): ");

        if (confirmation.equalsIgnoreCase("yes")) {
            students.remove(student);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    public void exitProgram() {
        System.out.println("Thank you for using Student Management System.");
    }

    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private int readPositiveInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = scanner.nextInt();
                scanner.nextLine();

                if (value > 0) {
                    return value;
                }

                System.out.println("Please enter a positive number.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    private double readMarks(String message) {
        while (true) {
            try {
                System.out.print(message);
                double marks = scanner.nextDouble();
                scanner.nextLine();

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter valid marks.");
                scanner.nextLine();
            }
        }
    }
}
