import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    // Inner class to represent a Student
    static class Student {
        private int rollNo;
        private String name;
        private int age;
        private String course;

        public Student(int rollNo, String name, int age, String course) {
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.course = course;
        }

        public int getRollNo() {
            return rollNo;
        }

        @Override
        public String toString() {
            return "Roll No: " + rollNo +
                    ", Name: " + name +
                    ", Age: " + age +
                    ", Course: " + course;
        }
    }

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 5) {
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println(" Exiting Student Management System. Goodbye!👋");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("=======================================");
        System.out.println("        Student Management System      ");
        System.out.println("=======================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll No");
        System.out.println("4. Delete Student by Roll No");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }

    private static void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int rollNo = Integer.parseInt(scanner.nextLine());

            //here I am checking if a roll number already exists
            for (Student s : students) {
                if (s.getRollNo() == rollNo) {
                    System.out.println("❌ Student with this roll number already exists.\n");
                    return;
                }
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Course: ");
            String course = scanner.nextLine();

            Student student = new Student(rollNo, name, age, course);
            students.add(student);
            System.out.println(" Student added successfully!\n");
        } catch (NumberFormatException e) {
            System.out.println(" Invalid number entered. Student not added.\n");
        }
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println(" No students found.\n");
            return;
        }
        System.out.println("📋 List of Students:");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    private static void searchStudent() {
        if (students.isEmpty()) {
            System.out.println(" No students to search.\n");
            return;
        }

        try {
            System.out.print("Enter Roll Number to search: ");
            int rollNo = Integer.parseInt(scanner.nextLine());

            for (Student s : students) {
                if (s.getRollNo() == rollNo) {
                    System.out.println(" Student found:");
                    System.out.println(s + "\n");
                    return;
                }
            }
            System.out.println("Student with Roll No " + rollNo + " not found.\n");
        } catch (NumberFormatException e) {
            System.out.println("Invalid roll number.\n");
        }
    }

    private static void deleteStudent() {
        if (students.isEmpty()) {
            System.out.println(" No students to delete.\n");
            return;
        }

        try {
            System.out.print("Enter Roll Number to delete: ");
            int rollNo = Integer.parseInt(scanner.nextLine());

            Student toRemove = null;
            for (Student s : students) {
                if (s.getRollNo() == rollNo) {
                    toRemove = s;
                    break;
                }
            }

            if (toRemove != null) {
                students.remove(toRemove);
                System.out.println("Student deleted successfully.\n");
            } else {
                System.out.println(" Student with Roll No " + rollNo + " not found.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Invalid roll number.\n");
        }
    }
}
