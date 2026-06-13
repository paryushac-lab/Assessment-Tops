
public class LoginOverloading {

    // Login using username and password
    void login(String username, String password) {
        System.out.println("Login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Login Successful");
        System.out.println("----------------------");
    }

    // Login using username, password, and OTP
    void login(String username, String password, int otp) {
        System.out.println("Login using Username, Password, and OTP");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("OTP: " + otp);
        System.out.println("Login Successful");
        System.out.println("----------------------");
    }

    // Login using phone number and password
    void login(long phoneNumber, String password) {
        System.out.println("Login using Phone Number and Password");
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Password: " + password);
        System.out.println("Login Successful");
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        LoginOverloading obj = new LoginOverloading();

        // Calling overloaded methods
        obj.login("admin", "admin123");

        obj.login("admin", "admin123", 123456);

        obj.login(9876543210L, "phonePass123");
    }
}
