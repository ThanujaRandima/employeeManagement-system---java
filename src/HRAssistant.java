// HR Assistant class with limited permissions
public class HRAssistant extends User {

    private EmployeeManager empManager; // Reference to employee management

    // Constructor: sets role as HR Assistant
    public HRAssistant(String username, EmployeeManager empManager) {
        super(username, "HR Assistant");
        this.empManager = empManager;
    }

    // Only search functionality is allowed
    @Override
    public void searchEmployee(String keyword) {
        empManager.searchEmployee(keyword);
    }
}
