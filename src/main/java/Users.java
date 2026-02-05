public class Users {
    int id;
    String name;
    String email;
    Users(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        System.out.println("User Created: " + name);

    }
    void login() {
        System.out.println("Login Successful");

    }
    void logout() {
        System.out.println("User Logout Successful");
    }
    void viewProfile() {
        System.out.println("id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
