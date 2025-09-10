import java.io.Serializable; // To allow file saving/loading

// Employee class represents an employee record
public class Employee implements Serializable {
    private String name;
    private String department;
    private String designation;

    // Constructor to set employee details
    public Employee(String name, String dept, String desig) {
        this.name = name;
        this.department = dept;
        this.designation = desig;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for department
    public String getDepartment() {
        return department;
    }

    // Getter for designation
    public String getDesignation() {
        return designation;
    }

    // String representation of an employee object
    @Override
    public String toString() {
        return "Name: " + name + ", Dept: " + department + ", Designation: " + designation;
    }
}
