// Abstract class representing common features of HR users
public abstract class User {
    protected String username; // Username of the user
    protected String role; // Role (HR Manager or HR Assistant)

    // Constructor initializes username and role
    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    // Getter for username
    public String getUsername() {
        return username;
    }

    // Getter for role
    public String getRole() {
        return role;
    }

    // Abstract method that must be implemented in child classes
    public abstract void searchEmployee(String keyword);
}
