# Assignment 1: Object-Oriented Student Management System

## Part A. Project Overview

The Object-Oriented Student Management System is a modular, console-based Java application designed to manage student records, track academic progress (GPA and earned credit hours), and handle course enrollments using object-oriented programming principles.

The project is organized into three classes:

- Student: Represents an individual student, encapsulating personal details, academic progression metrics, and field-level validation rules.
- Course: Represents a course roster using an array of Student objects, demonstrating object composition and course-level analytics.
- Main: Acts as the driver program, creating student and course objects, updating academic data, running array-processing routines, and printing results to the console.

The application integrates core Java and OOP concepts:

- Variables, Data Types, Conditions, and Loops: Uses String, int, and double fields, conditional checks for input validation and business rules, and loops (for, enhanced for-each) for array traversal and calculations.
- Encapsulation and Data Hiding: Keeps class fields private and exposes controlled access through public getters, setters, and domain methods.
- Arrays of Objects and Composition: Uses Student[] arrays both in Course (a "has-a" composition relationship) and in Main for cohort-wide statistics.

---

## Part B. Project Structure & Class Design

assignment1-student-management/
  docs/
    screenshots/
      run-output.png
  src/
    Student.java
    Course.java
    Main.java
  .gitignore
  README.md

### Student.java
- Stores name, id, major, gpa (default 0.0), and credits (default 0), along with constants for honors eligibility (3.5) and maximum GPA (4.0).
- Validates non-empty strings, non-negative/positive credits, and GPA bounds (0.0 to 4.0), throwing IllegalArgumentException on invalid input.
- Provides addCredits(int c), updateGPA(double newGPA), isHonors(), and a formatted toString() representation.

### Course.java
- Stores courseName, instructor, and a fixed-size Student[] roster.
- Provides addStudent(Student s, int index) with null and index boundary checks, courseAverageGPA() ignoring null slots, highestCreditStudent(), and toString().

### Main.java
- Implements static helper methods for array statistics: getTopStudent(Student[] arr), countHonors(Student[] arr), and totalCredits(Student[] arr).
- Instantiates sample Student and Course objects, updates GPAs and credits, and prints full reports to the console.

---

## Part C. How to Run

1. Open the project in IntelliJ IDEA with JDK 27 configured.
2. Ensure Student.java, Course.java, and Main.java are located inside src/.
3. Run Main.java (main(String[] args)).

---

## Part D. Execution & Console Output

Running Main in IntelliJ IDEA with JDK 27 executes all student, array-statistics, and course-summary checks and exits with code 0.

![Console Output Screenshot](docs/screenshots/run-output.png)

---

## Part E. Reflection

Working on this assignment helped reinforce core object-oriented programming concepts in Java, particularly encapsulation, data validation, and object composition. Designing the Student class with private fields, controlled getters/setters, and input checks made it clear how to protect object state from invalid values such as negative credits or out-of-range GPAs.

Building the Course class and static helper methods in Main highlighted how arrays of objects can be used to aggregate data and compute summary statistics, while also requiring null checks and bounds handling to keep the program safe. Running and testing the code in IntelliJ IDEA with JDK 27 and organizing the console output screenshot in docs/screenshots/run-output.png rounded out the workflow from implementation to documentation.
