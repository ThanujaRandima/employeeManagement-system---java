import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create the employee management system instance
        EmployeeManager empManager = new EmployeeManager();

        // Create Scanner object to read input from console
        Scanner scanner = new Scanner(System.in);
        String input;

        // Main loop to select user role or exit
        while (true) {
            System.out.println("\n==== Welcome to HR Management System ====");
            System.out.println("Choose user role (1) HR Manager (2) HR Assistant (0) Exit:");
            input = scanner.nextLine().trim(); // Read user input and remove extra spaces

            if (input.equals("0")) {
                System.out.println("Exiting...");  // Exit the program
                break;
            } else if (input.equals("1")) {
                // Ask for HR Manager password
                System.out.print("Enter HR Manager password: ");
                String password = scanner.nextLine().trim();

                if (password.equals("admin")) {
                    System.out.println("Login successful as HR Manager.");
                    HRManager manager = new HRManager("admin", empManager); // Create HR Manager instance
                    managerMenu(scanner, manager, empManager);    // Show HR Manager menu (pass empManager for delete)
                } else {
                    System.out.println("Incorrect password. Access denied.");
                }

            } else if (input.equals("2")) {
                // Ask for HR Assistant password
                System.out.print("Enter HR Assistant password: ");
                String password = scanner.nextLine().trim();

                if (password.equals("hrass")) {
                    System.out.println("Login successful as HR Assistant.");
                    HRAssistant assistant = new HRAssistant("assistant1", empManager); // Create HR Assistant
                    assistantMenu(scanner, assistant); // Show HR Assistant menu
                } else {
                    System.out.println("Incorrect password. Access denied.");
                }

            } else {
                System.out.println("Invalid choice."); // Input validation
            }
        }

        scanner.close(); // Close scanner resource
    }

    // Menu for HR Manager with full system access (added delete employee/department options)
    private static void managerMenu(Scanner scanner, HRManager manager, EmployeeManager empManager) {
        while (true) {
            // Display menu options including delete employee/department
            System.out.println("\nHR Manager Menu:");
            System.out.println("1. Add Department");
            System.out.println("2. Add Designation");
            System.out.println("3. Add Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Remove Employee");   // New option
            System.out.println("6. Remove Department"); // New option
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim(); // Read user choice

            switch (choice) {
                case "1":
                    System.out.print("Enter Department Name: ");
                    String deptName = scanner.nextLine().trim(); // Read department name

                    if (!deptName.isEmpty()) {
                        manager.addDepartment(deptName);  // Add department
                    } else {
                        System.out.println("Department name cannot be empty.");
                    }
                    break;

                case "2":
                    System.out.print("Enter Designation Name: ");
                    String desigName = scanner.nextLine().trim(); // Read designation name

                    if (!desigName.isEmpty()) {
                        manager.addDesignation(desigName); // Add designation
                    } else {
                        System.out.println("Designation name cannot be empty.");
                    }
                    break;

                case "3":
                    System.out.print("Enter Employee Name: ");
                    String empName = scanner.nextLine().trim();

                    System.out.print("Enter Department: ");
                    String empDept = scanner.nextLine().trim();

                    System.out.print("Enter Designation: ");
                    String empDesig = scanner.nextLine().trim();

                    if (empDept.isEmpty()) {
                        System.out.println("Employee department cannot be empty.");
                        break;
                    }
                    if (empDesig.isEmpty()) {
                        System.out.println("Employee designation cannot be empty.");
                        break;
                    }

                    manager.addEmployee(empName, empDept, empDesig);
                    break;

                case "4":
                    System.out.print("Enter search keyword: ");
                    String keyword = scanner.nextLine().trim();
                    manager.searchEmployee(keyword);
                    break;

                case "5":  // Delete employee option
                    System.out.print("Enter employee name to delete: ");
                    String nameToDelete = scanner.nextLine().trim();
                    boolean removed = empManager.deleteEmployeeByName(nameToDelete); // Delete employee from empManager
                    if (removed) {
                        System.out.println("Employee '" + nameToDelete + "' deleted successfully.");
                    } else {
                        System.out.println("Employee '" + nameToDelete + "' not found.");
                    }
                    break;

                case "6":  // Delete department option
                    System.out.print("Enter department name to delete: ");
                    String deptToDelete = scanner.nextLine().trim();
                    boolean deptRemoved = empManager.deleteDepartmentByName(deptToDelete); // Delete department and related employees
                    if (deptRemoved) {
                        System.out.println("Department '" + deptToDelete + "' deleted successfully.");
                    } else {
                        System.out.println("Department '" + deptToDelete + "' not found.");
                    }
                    break;

                case "0":
                    System.out.println("Logging out HR Manager...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Menu for HR Assistant with limited access (only search)
    private static void assistantMenu(Scanner scanner, HRAssistant assistant) {
        while (true) {
            System.out.println("\nHR Assistant Menu:");
            System.out.println("1. Search Employee");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter search keyword: ");
                    String keyword = scanner.nextLine().trim();
                    assistant.searchEmployee(keyword);
                    break;

                case "0":
                    System.out.println("Logging out HR Assistant...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
