# Student Result Management System (Simple Version)

A beginner-friendly console-based Student Result Management System in Java.
Just **2 files**, no packages, no design patterns, no build tool — copy,
compile, run.

## Features

- Add students
- Add marks for a student, subject by subject
- View a single student's result (total, percentage, grade, pass/fail)
- View all students with their overall grade
- Basic input validation (marks must be 0–100, must be a whole number)
- Pre-seeded with 3 demo students so you can explore right away

## OOP Concepts Used

- **Encapsulation** — `Student` keeps its fields (`id`, `name`, `marks`)
  private and only exposes them through methods like `getTotalMarks()`,
  `getGrade()`, `isPass()`.
- **Single Responsibility** — `Student` knows how to calculate its own
  result; `Main` only handles the menu and user input.
- **Collections** — a `Map<String, Integer>` stores subject → marks per
  student; a `List<Student>` holds all students.

This version deliberately skips things like custom exceptions, the
Singleton pattern, and package structure — those are shown in the
[full version](#) if you want to extend this into a bigger project later.

## Grading Scale

| % Range | Grade |
|---|---|
| 90–100 | A+ |
| 80–89  | A  |
| 70–79  | B  |
| 60–69  | C  |
| 50–59  | D  |
| 40–49  | E  |
| 0–39   | F (Fail) |

A student's overall result is PASS only if **every** subject is 40+, even
if the average looks fine.

## How to Run

Requires JDK 11+. No packages, so no folder structure to worry about —
just compile both files together from the same directory:

```bash
javac Main.java Student.java
java Main
```

## Sample Run

```
=========================================
   STUDENT RESULT MANAGEMENT SYSTEM
=========================================
1. Add Student
2. Add Marks for a Student
3. View Student Result
4. View All Students
5. Exit
Choose an option: 3
Enter Student ID: S001
---------------------------------------
Student ID   : S001
Name         : Aditya Sharma
---------------------------------------
Mathematics     : 92/100
Physics         : 85/100
English         : 78/100
---------------------------------------
Total Marks  : 255/300
Percentage   : 85.00%
Grade        : A
Result       : PASS
---------------------------------------
```

## Possible Extensions

- Add a `deleteStudent` or `updateMarks` option
- Save/load students to a text file so data isn't lost on exit
- Sort/rank students by percentage
- Split into packages and add custom exceptions once you're comfortable
  with this simpler version — that's the natural next step

## License

MIT — free to use for learning, coursework, or as a starting point.
