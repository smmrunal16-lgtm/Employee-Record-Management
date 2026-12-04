import java.util.List;
import java.util.Scanner;

/** Console application entry point. */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeManager manager = new EmployeeManager();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("========================================");
        System.out.println("       EMPLOYEE RECORD MANAGEMENT");
        System.out.println("========================================");
        while (running) {
            printMenu();
            switch (readInt("Enter your choice: ")) {
                case 1: addEmployee(); break;
                case 2: updateEmployee(); break;
                case 3: deleteEmployee(); break;
                case 4: searchEmployee(); break;
                case 5: displayEmployees(); break;
                case 6: running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice. Select 1 to 6.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------- MAIN MENU ---------------");
        System.out.println("1. Add Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Display All Employees");
        System.out.println("6. Exit");
        System.out.println("---------------------------------------");
    }

    private static void addEmployee() {
        try {
            int id = readInt("Employee ID: ");
            String name = readText("Employee name: ");
            String department = readText("Department: ");
            double salary = readDouble("Salary: ");
            if (manager.addEmployee(new Employee(id, name, department, salary)))
                System.out.println("Employee added successfully.");
            else System.out.println("That employee ID already exists.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void updateEmployee() {
        int id = readInt("Employee ID to update: ");
        if (manager.findEmployee(id) == null) {
            System.out.println("Employee not found.");
            return;
        }
        try {
            String name = readText("New name: ");
            String department = readText("New department: ");
            double salary = readDouble("New salary: ");
            manager.updateEmployee(id, name, department, salary);
            System.out.println("Employee updated successfully.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void deleteEmployee() {
        int id = readInt("Employee ID to delete: ");
        System.out.println(manager.deleteEmployee(id) ? "Employee deleted." : "Employee not found.");
    }

    private static void searchEmployee() {
        int id = readInt("Employee ID to search: ");
        Employee employee = manager.findEmployee(id);
        System.out.println(employee == null ? "Employee not found." : employee);
    }

    private static void displayEmployees() {
        List<Employee> all = manager.getAllEmployees();
        if (all.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }
        System.out.println("\n--- Employee Records (" + all.size() + ") ---");
        for (Employee employee : all) System.out.println(employee);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= 0) return value;
                System.out.println("Enter a valid non-negative salary.");
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}
