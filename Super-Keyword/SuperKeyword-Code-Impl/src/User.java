
public class User {

    String name;
    String email;
    String role;
    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
        System.out.println("User constructor executed.");
    }
    public void displayDetails() {

        System.out.println("Employee Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);

    }
}