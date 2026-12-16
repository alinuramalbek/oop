# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project implements a console-based **Student Management System** in Java using core Object-Oriented Programming (OOP) principles. The goal of the application is to model students and academic courses, manage student grades and earned credits safely, and compute summary statistics across groups of students.

The program integrates fundamental Java concepts—primitive data types, gconditional statements, loops, and arrays of objects—with object-oriented design practices such as **encapsulation**, **data hiding**, **constructors**, **instance and static methods**, and **class composition**.

---

## B. Class Descriptions

### 1. `Student` Class (`src/Student.java`)
Represents an individual university student and encapsulates their academic profile:
* **Private Fields:**
  * `name` (`String`): Student's full name.
  * `id` (`String`): Unique student identification number.
  * `major` (`String`): Student's academic program.
  * `gpa` (`double`): Current Grade Point Average (`0.0` to `4.0`).
  * `credits` (`int`): Total earned credits.
* **Constructor:**
  * `Student(String name, String id, String major)` initializes the student's identity fields and sets default values `gpa = 0.0` and `credits = 0`.
* **Methods:**
  * Getters and setters for all private fields with input validation to prevent empty strings, negative credits, or out-of-range GPAs.
  * `addCredits(int c)`: Adds positive earned credits to the current total.
  * `updateGPA(double newGPA)`: Updates the student's GPA within `[0.0, 4.0]`.
  * `isHonors()`: Returns `true` if `gpa >= 3.5`, and `false` otherwise.
  * `toString()`: Returns a formatted textual summary of the student.

### 2. `Course` Class (`src/Course.java`)
Models an academic course and demonstrates a **has-a (composition)** relationship by maintaining an array of `Student` objects:
* **Private Fields:**
  * `courseName` (`String`): Title of the course.
  * `instructor` (`String`): Name of the course instructor.
  * `students` (`Student[]`): Fixed-size array storing enrolled `Student` instances.
* **Constructor:**
  * `Course(String courseName, String instructor, int size)` sets course details and allocates the `students` array of the specified size.
* **Methods:**
  * `addStudent(Student s, int index)`: Safely inserts a `Student` object at `index` with null and bounds checking.
  * `courseAverageGPA()`: Iterates over enrolled students and returns their average GPA.
  * `highestCreditStudent()`: Finds and returns the `Student` with the highest number of earned credits.
  * `toString()`: Returns a formatted overview of the course, enrollment count, and average GPA.

### 3. `Main` Driver Class (`src/Main.java`)
Demonstrates system functionality by creating five `Student` instances, updating their GPAs and credits, enrolling them in a `Course`, and executing static array-processing methods (`getTopStudent`, `countHonors`, and `totalCredits`).

---

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src` directory:
   ```bash
   cd src
   ```
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the driver program:
   ```bash
   java Main
   ```

---

## D. Screenshots

*(Place your terminal output screenshots inside `docs/screenshots/` and link them below)*

```markdown
![Program Output](docs/screenshots/output.png)
```

---

## E. Reflection Section

Through this assignment, I strengthened my understanding of how Java classes, constructors, and arrays of objects work together in a structured application. Implementing both instance methods inside `Student` and `Course` and static helper methods in `Main` clarified the difference between object-specific behavior and utility operations over collections of objects.

One of the main challenges was handling edge cases cleanly—such as preventing `NullPointerException` when iterating over partially filled `Student[]` arrays in `Course`, validating array indices in `addStudent`, and ensuring package/directory paths matched when compiling from the terminal. Applying encapsulation and access modifiers (`private` fields with controlled `public` getters/setters) made the code much safer and easier to maintain, because invalid values like negative credits or out-of-bounds GPAs are caught in one central place rather than scattered across the program.