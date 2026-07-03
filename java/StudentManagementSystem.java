import java.util.*;

class Student {
    int id;
    String name;
    int age;
    double marks;

    Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    void display() {
        System.out.printf("%-5d %-15s %-5d %-8.2f%n", id, name, age, marks);
    }
}

public class StudentManagementSystem {
    private static List<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> searchStudent();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        int id = readInt("Enter ID: ");
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        int age = readInt("Enter Age: ");
        double marks = readDouble("Enter Marks: ");
        students.add(new Student(id, name, age, marks));
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-5s %-15s %-5s %-8s%n", "ID", "Name", "Age", "Marks");
        for (Student s : students) s.display();
    }

    private static void updateStudent() {
        int id = readInt("Enter ID to update: ");
        for (Student s : students) {
            if (s.id == id) {
                sc.nextLine();
                System.out.print("Enter new Name: ");
                s.name = sc.nextLine();
                s.age = readInt("Enter new Age: ");
                s.marks = readDouble("Enter new Marks: ");
                System.out.println("Student updated successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter ID to delete: ");
        boolean removed = students.removeIf(s -> s.id == id);
        System.out.println(removed ? "Student deleted successfully." : "Student not found.");
    }

    private static void searchStudent() {
        int id = readInt("Enter ID to search: ");
        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        return sc.nextDouble();
    }
}
