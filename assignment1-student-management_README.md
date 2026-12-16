# Assignment 1: Object-Oriented Student Management System

Author: Sarina Daiana, ST-2607

## A. Project Overview

This project is a simple student management system in Java. It consists of three classes:

* `Student` stores the data of one student (name, ID, major, GPA, credits).
* `Course` stores an array of `Student` objects and calculates the average GPA and the student with the most credits.
* `Main` is the driver program: it creates students, changes their GPA and credits, creates a course, and processes an array of students with static methods.

The project uses data types and variables, conditions, loops, arrays of objects, constructors, encapsulation (private fields with getters and setters), and composition between `Course` and `Student`.

## B. Class Descriptions

### Student

* **Fields (private):** `name`, `id`, `major`, `gpa`, `credits`.
* **Constructor:** `Student(String name, String id, String major)` sets these three values and initializes `gpa = 0.0` and `credits = 0`.
* **Methods:**
  * getters and setters for all fields (the setters for `gpa` and `credits` reject invalid values);
  * `addCredits(int c)` increases credits;
  * `updateGPA(double newGPA)` sets the GPA;
  * `isHonors()` returns `true` if `gpa >= 3.5`;
  * `toString()` returns a text description of the student.

### Course

* **Fields (private):** `courseName`, `instructor`, `students[]`.
* **Constructor:** `Course(String courseName, String instructor, int size)` creates an empty array of the given size.
* **Methods:** `addStudent(Student s, int index)` inserts a student (checks `null` and the index); `courseAverageGPA()`; `highestCreditStudent()`; `toString()`.
* **Composition:** a `Course` contains an array of `Student` objects. The array is private, so only the `Course` class decides how students are added and used.

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

![Program Output](docs/screenshots/output.png)

The screenshot shows the printed students, the course summary with the highest-credit student and average GPA, the error-handling demo, and the array processing results (top student, number of honors students, total credits).

## E. Reflection

In this assignment I learned how to build a simple Java project with three classes (`Student`, `Course`, and `Main`). I learned how to protect data by making fields private and changing them only through getters, setters, and other methods, so a student cannot get an invalid GPA or negative credits. I also learned how composition works: the `Course` class contains an array of `Student` objects and uses loops to calculate the average GPA and find the student with the most credits.

The main challenges were working with empty places in the array (`null`) and checking the index in `addStudent`. Working with GitHub was also new for me, so I learned how to organize files and make clear commits. Encapsulation and OOP made the code easier to read and change because each class has one clear job and protects its own data.
