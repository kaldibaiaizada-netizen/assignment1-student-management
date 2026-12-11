# Assignment 1: Object-Oriented Student Management System

## Section A. Project Overview

The **Object-Oriented Student Management System** is a modular, console-based Java application designed to manage student records, track academic progress (GPA and earned credit hours), and handle course enrollments using object-oriented programming principles.

The project is organized into three classes:
- **Student**: Represents an individual student, encapsulating personal details, academic progression metrics, and field-level validation rules.
- **Course**: Represents a course roster using an array of `Student` objects, demonstrating object composition and course-level analytics.
- **Main**: Acts as the driver program, creating student and course objects, updating academic data, running array-processing routines, and printing results to the console.

The application integrates key Java and OOP concepts:
- **Variables, Data Types, Conditions, and Loops**: Uses `String`, `int`, and `double` fields, conditional checks (`if`/`else`) for input validation and business rules, and loops (`for`, enhanced `for-each`) for array traversal and calculations.
- **Encapsulation and Data Hiding**: Keeps class fields `private` and exposes controlled access through public getters, setters, and domain methods.
- **Arrays of Objects and Composition**: Uses `Student[]` arrays both in `Course` (a "has-a" composition relationship) and in `Main` for cohort-wide data processing.

---

## Section B. Class Descriptions

### 1. Student Class
- **Private Fields**:
  - `name` (`String`): Student's full name.
  - `id` (`String`): Student's unique ID.
  - `major` (`String`): Student's academic major/program.
  - `gpa` (`double`): Student's current GPA (from `0.0` to `4.0`).
  - `credits` (`int`): Total earned credits.
- **Constructor**:
  - `Student(String name, String id, String major)`: Initializes `name`, `id`, and `major` with non-blank validation, and sets `gpa = 0.0` and `credits = 0`.
- **Methods**:
  - Getters and setters for all fields (`getName`, `setName`, `getId`, `setId`, `getMajor`, `setMajor`, `getGpa`, `setGpa`, `getCredits`, `setCredits`), validating non-empty text fields, GPA range (`0.0`–`4.0`), and non-negative credits.
  - `addCredits(int c)`: Adds positive credits `c` to the student's total credits.
  - `updateGPA(double newGPA)`: Updates the student's GPA after validating the `0.0`–`4.0` range.
  - `isHonors()`: Returns `true` if `gpa >= 3.5`, otherwise `false`.
  - `toString()`: Returns a formatted string summarizing the student's ID, name, major, GPA, credits, and honors status.

### 2. Course Class & Composition Relationship
- **Composition ("Has-A" Relationship)**:
  - A `Course` object owns and manages an array of `Student` objects (`Student[]`), encapsulating roster storage and course calculations inside the `Course` class.
- **Private Fields**:
  - `courseName` (`String`): Name of the course.
  - `instructor` (`String`): Name of the instructor.
  - `students` (`Student[]`): Array storing enrolled `Student` objects.
- **Constructor**:
  - `Course(String courseName, String instructor, int arraySize)`: Sets the course name and instructor, and allocates a `Student` array of size `arraySize`.
- **Methods**:
  - `addStudent(Student s, int index)`: Inserts `Student s` at `index` with bounds and `null` checks.
  - `courseAverageGPA()`: Computes and returns the average GPA across non-null enrolled students.
  - `highestCreditStudent()`: Returns the enrolled `Student` with the highest number of credits.
  - `toString()`: Returns a summary of the course name, instructor, enrollment count/capacity, and average GPA.

### 3. Main Driver Class
- **Driver Workflow**:
  - Creates at least five `Student` objects, updates their GPAs and credits, and prints their details via `toString()`.
  - Creates a `Course` object, enrolls students using `addStudent`, and prints the course summary, average GPA, and highest-credit student.
- **Static Array-Processing Methods**:
  - `getTopStudent(Student[] arr)`: Returns the student with the highest GPA in the array.
  - `countHonors(Student[] arr)`: Returns the number of students with `GPA >= 3.5`.
  - `totalCredits(Student[] arr)`: Returns the total sum of credits earned across the array.

---

## Section C. Instructions to Compile and Run

### From the `src/` directory
```bash
javac *.java
java Main
