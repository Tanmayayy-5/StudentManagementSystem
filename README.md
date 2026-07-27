# Student Management System

A simple console-based Student Management System built using only Core Java and Object-Oriented Programming concepts.

This project is suitable for college students who are learning Java basics such as classes, objects, constructors, encapsulation, `ArrayList`, loops, `switch-case`, methods, exception handling, and CRUD operations.

## Features

- Add a student
- View all students in a formatted table
- Search student by ID
- Update student details
- Delete student after confirmation
- Prevent duplicate student IDs
- Validate basic input
- Handle invalid number input using `InputMismatchException`

## Folder Structure

```text
StudentManagementSystem/
|
├── src/
|   ├── Main.java
|   ├── Student.java
|   └── StudentService.java
└── README.md
```

## Technologies Used

- Core Java
- Object-Oriented Programming
- Console input using `Scanner`
- `ArrayList<Student>` for storing student data

No database, file handling, GUI, Maven, Gradle, Spring Boot, JDBC, Hibernate, or external libraries are used.

## Java Files

### Student.java

Contains the `Student` class with private fields, constructors, getters, setters, and `toString()`.

### StudentService.java

Contains the main business logic for adding, viewing, searching, updating, and deleting students.

### Main.java

Contains the `main()` method and displays the menu using a loop and `switch-case`.

## Compilation Instructions

Open a terminal in the project folder:

```bash
javac src/*.java
```

Run the program:

```bash
java -cp src Main
```

## Example Console Output

```text
===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 1

--- Add Student ---
Enter student ID: 101
Enter student name: Rahul Sharma
Enter student age: 20
Enter course: BCA
Enter marks: 87.5
Student added successfully.

===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 2

--- All Students ---
ID       Name                 Age    Course          Marks
------------------------------------------------------------
101      Rahul Sharma         20     BCA             87.50

===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 3

--- Search Student ---
Enter student ID to search: 101

Student details:
Student ID: 101
Name: Rahul Sharma
Age: 20
Course: BCA
Marks: 87.5

===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 4

--- Update Student ---
Enter student ID to update: 101
Current student details:
Student ID: 101
Name: Rahul Sharma
Age: 20
Course: BCA
Marks: 87.5
Enter new name: Rahul Sharma
Enter new age: 21
Enter new course: MCA
Enter new marks: 90
Student updated successfully.

===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 5

--- Delete Student ---
Enter student ID to delete: 101
Student details:
Student ID: 101
Name: Rahul Sharma
Age: 21
Course: MCA
Marks: 90.0
Are you sure you want to delete this student? (yes/no): yes
Student deleted successfully.

===== Student Management System =====
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter your choice: 6
Thank you for using Student Management System.
```

## Concepts Demonstrated

- Classes and objects
- Constructors
- Encapsulation
- Getters and setters
- `ArrayList`
- Loops
- `switch-case`
- Methods
- Object manipulation
- Basic exception handling
- CRUD operations
