import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedDemoData();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    addMarks();
                    break;
                case "3":
                    viewResult();
                    break;
                case "4":
                    viewAllStudents();
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=========================================");
        System.out.println("   STUDENT RESULT MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        System.out.println("1. Add Student");
        System.out.println("2. Add Marks for a Student");
        System.out.println("3. View Student Result");
        System.out.println("4. View All Students");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        if (findStudent(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        students.add(new Student(id, name));
        System.out.println("Student added successfully.");
    }

    private static void addMarks() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("No student found with ID: " + id);
            return;
        }

        System.out.print("Enter Subject Name: ");
        String subject = scanner.nextLine().trim();

        System.out.print("Enter Marks (out of 100): ");
        try {
            int marks = Integer.parseInt(scanner.nextLine().trim());
            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                return;
            }
            student.addMark(subject, marks);
            System.out.println("Marks added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole number for marks.");
        }
    }

    private static void viewResult() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("No student found with ID: " + id);
            return;
        }

        if (student.getMarks().isEmpty()) {
            System.out.println("No marks recorded yet for this student.");
            return;
        }

        student.printResult();
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : students) {
            String status = s.getMarks().isEmpty() ? "No marks yet" : s.getGrade() + " (" + (s.isPass() ? "PASS" : "FAIL") + ")";
            System.out.printf("%-8s | %-20s | %s%n", s.getId(), s.getName(), status);
        }
    }

    private static Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    private static void seedDemoData() {
        Student s1 = new Student("S001", "Aditya Sharma");
        s1.addMark("Mathematics", 92);
        s1.addMark("Physics", 85);
        s1.addMark("English", 78);
        students.add(s1);

        Student s2 = new Student("S002", "Priya Verma");
        s2.addMark("Mathematics", 65);
        s2.addMark("Physics", 58);
        s2.addMark("English", 72);
        students.add(s2);

        Student s3 = new Student("S003", "Rahul Khanna");
        s3.addMark("Mathematics", 35);
        s3.addMark("Physics", 44);
        s3.addMark("English", 50);
        students.add(s3);
    }
}
