import java.util.*;

class Employee {
    int empId;
    String name;
    String department;
    double salary;

    Employee(int empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.printf("%-6d %-15s %-12s %-10.2f%n", empId, name, department, salary);
    }
}

public class EmployeeManagementSystem {
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> giveRaise();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Employee Management System =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Give Raise (%)");
        System.out.println("6. Exit");
    }

    private static void addEmployee() {
        int id = readInt("Enter Employee ID: ");
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        double salary = readDouble("Enter Salary: ");
        employees.add(new Employee(id, name, dept, salary));
        System.out.println("Employee added successfully.");
    }

    private static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-6s %-15s %-12s %-10s%n", "ID", "Name", "Department", "Salary");
        for (Employee e : employees) e.display();
    }

    private static void updateEmployee() {
        int id = readInt("Enter Employee ID to update: ");
        for (Employee e : employees) {
            if (e.empId == id) {
                sc.nextLine();
                System.out.print("Enter new Name: ");
                e.name = sc.nextLine();
                System.out.print("Enter new Department: ");
                e.department = sc.nextLine();
                e.salary = readDouble("Enter new Salary: ");
                System.out.println("Employee updated successfully.");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    private static void deleteEmployee() {
        int id = readInt("Enter Employee ID to delete: ");
        boolean removed = employees.removeIf(e -> e.empId == id);
        System.out.println(removed ? "Employee deleted successfully." : "Employee not found.");
    }

    private static void giveRaise() {
        int id = readInt("Enter Employee ID: ");
        double percent = readDouble("Enter raise percentage: ");
        for (Employee e : employees) {
            if (e.empId == id) {
                e.salary += e.salary * (percent / 100);
                System.out.printf("New salary: %.2f%n", e.salary);
                return;
            }
        }
        System.out.println("Employee not found.");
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
