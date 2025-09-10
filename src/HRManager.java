import java.util.List;

// HR Manager class extending User with full access to manage the system
public class HRManager extends User {

    private EmployeeManager empManager; // Reference to central employee management system

    // Constructor passes username and role to superclass
    public HRManager(String username, EmployeeManager empManager) {
        super(username, "HR Manager"); // Sets role as "HR Manager"
        this.empManager = empManager;
    }

    // Add a department to the system, returns false if duplicate
    public boolean addDepartment(String name) {
        boolean success = empManager.addDepartment(new Department(name));
        if (!success) {
            System.out.println("Department '" + name + "' already exists.");
        } else {
            System.out.println("Department '" + name + "' added.");
        }
        return success;
    }

    // Add a job title/designation to the system
    public void addDesignation(String name) {
        empManager.addDesignation(new Designation(name));
        System.out.println("Designation '" + name + "' added.");
    }

    // Add a new employee with given details, checks for empty dept/designation and valid department
    public boolean addEmployee(String name, String dept, String desig) {
        if (dept == null || dept.isEmpty()) {
            System.out.println("Department cannot be empty.");
            return false;
        }
        if (desig == null || desig.isEmpty()) {
            System.out.println("Designation cannot be empty.");
            return false;
        }
        boolean success = empManager.addEmployee(new Employee(name, dept, desig));
        if (success) {
            System.out.println("Employee '" + name + "' added.");
        }
        return success;
    }

    // Simulate creating a new HR Assistant (this doesn't save to file)
    public void createAssistant(String username) {
        System.out.println("HR Assistant " + username + " created successfully.");
        // Future: You could save to file here
    }

    // Override search function using employee manager's logic
    @Override
    public void searchEmployee(String keyword) {
        empManager.searchEmployee(keyword);
    }
}
