import java.io.*;
import java.util.*;

// Class that manages employees, departments, and designations
public class EmployeeManager {
    private List<Department> departments = new ArrayList<>(); // Stores all departments
    private List<Designation> designations = new ArrayList<>(); // Stores all designations
    private List<Employee> employees = new ArrayList<>(); // Stores all employees
    private final String FILE_PATH = "employees.dat"; // File path to save employee data

    // Constructor loads saved employee data from file (if any)
    public EmployeeManager() {
        loadData();
    }

    // Check if a department exists by name (case insensitive)
    public boolean departmentExists(String deptName) {
        for (Department d : departments) {
            if (d.getName().equalsIgnoreCase(deptName)) {
                return true;
            }
        }
        return false;
    }

    // Add a new department only if not duplicate
    // Returns true if added successfully, false if duplicate
    public boolean addDepartment(Department dept) {
        if (departmentExists(dept.getName())) {
            return false; // duplicate found, do not add
        }
        departments.add(dept);
        return true;
    }

    // Check if a designation exists by name (case insensitive)
    public boolean designationExists(String desigName) {
        for (Designation d : designations) {
            if (d.getName().equalsIgnoreCase(desigName)) {
                return true;
            }
        }
        return false;
    }

    // Adds a new designation (duplicates allowed per your note)
    public void addDesignation(Designation desig) {
        designations.add(desig);
    }

    // Adds a new employee after validating department exists
    // Returns true if added successfully, false if validation fails
    public boolean addEmployee(Employee emp) {
        if (!departmentExists(emp.getDepartment())) {
            System.out.println("Error: Department '" + emp.getDepartment() + "' does not exist.");
            return false;
        }
        // Optionally, you could check designation existence here
        // For now, duplicates allowed, so no check needed

        employees.add(emp);
        saveData();
        return true;
    }

    // Searches employees by keyword in name, department or designation
    public void searchEmployee(String keyword) {
        System.out.println("Search Results:");
        boolean found = false; // Flag to track if any match is found
        for (Employee emp : employees) {
            if (emp.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    emp.getDepartment().toLowerCase().contains(keyword.toLowerCase()) ||
                    emp.getDesignation().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(emp); // Print matching employee
                found = true;
            }
        }
        if (!found) {
            System.out.println("Cannot found : '" + keyword + "'");
        }
    }

    // Delete employee by name (case insensitive)
    // Returns true if employee deleted, false if not found
    public boolean deleteEmployeeByName(String name) {
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getName().equalsIgnoreCase(name)) {
                iterator.remove();  // Remove employee from list
                saveData();         // Save changes to file
                return true;
            }
        }
        return false; // Employee not found
    }

    // Delete department by name (case insensitive)
    // Also deletes employees belonging to that department
    // Returns true if department found and deleted, false if not found
    public boolean deleteDepartmentByName(String departmentName) {
        Iterator<Department> deptIterator = departments.iterator();
        boolean found = false;

        // Find and remove department
        while (deptIterator.hasNext()) {
            Department dept = deptIterator.next();
            if (dept.getName().equalsIgnoreCase(departmentName)) {
                deptIterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            // Remove employees belonging to this department
            employees.removeIf(emp -> emp.getDepartment().equalsIgnoreCase(departmentName));
            saveData();  // Save changes after deletions
        }

        return found;
    }

    // Saves employee list to a file
    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            out.writeObject(employees); // Save employee list
        } catch (IOException e) {
            System.out.println("Error saving employee data: " + e.getMessage());
        }
    }

    // Loads employee list from file if it exists
    private void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            employees = (List<Employee>) in.readObject(); // Load and cast the list
        } catch (FileNotFoundException e) {
            employees = new ArrayList<>(); // First run - file not found, so use empty list
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading employee data: " + e.getMessage());
        }
    }
}
