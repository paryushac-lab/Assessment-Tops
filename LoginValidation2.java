// Custom Exception Class

class InvalidLoginException extends Exception {

    public InvalidLoginException(String message) {
        super(message);
    }
}

public class LoginValidation2 {

    // Method to validate login
    static void validateLogin(String username, String password)
            throws InvalidLoginException {

        String validUsername = "admin";
        String validPassword = "admin123";

        if (username.equals(validUsername)
                && password.equals(validPassword)) {

            System.out.println("Login Successful");
        } else {
            throw new InvalidLoginException(
                    "Invalid Username or Password");
        }
    }

    public static void main(String[] args) {

        try {
            // Test Login Credentials
            validateLogin("admin", "wrong123");

        } catch (InvalidLoginException e) {

            System.out.println("Login Failed!");
            System.out.println("Reason: " + e.getMessage());

        }

        System.out.println("Program Continues Running...");
    }
}
