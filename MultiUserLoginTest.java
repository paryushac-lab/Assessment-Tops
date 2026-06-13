
import java.util.HashMap;
import java.util.Map;

public class MultiUserLoginTest {

    public static void main(String[] args) {

        // Valid credentials
        String validUsername = "admin";
        String validPassword = "admin123";

        // Store multiple test credentials
        HashMap<String, String> credentials = new HashMap<>();

        credentials.put("admin", "admin123");
        credentials.put("user1", "pass123");
        credentials.put("admin", "wrongpass");
        credentials.put("testuser", "test123");

        // Iterate through credentials and validate login
        for (Map.Entry<String, String> entry : credentials.entrySet()) {

            String username = entry.getKey();
            String password = entry.getValue();

            System.out.println("Testing Login:");
            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            if (username.equals(validUsername)
                    && password.equals(validPassword)) {
                System.out.println("Result: Login Successful");
            } else {
                System.out.println("Result: Access Denied");
            }

            System.out.println("---------------------");
        }
    }
}
