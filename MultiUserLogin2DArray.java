
public class MultiUserLogin2DArray {

    public static void main(String[] args) {

        String validUsername = "admin";
        String validPassword = "admin123";

        String[][] credentials = {
            {"admin", "admin123"},
            {"user1", "pass123"},
            {"admin", "wrongpass"},
            {"testuser", "test123"}
        };

        for (String[] user : credentials) {

            String username = user[0];
            String password = user[1];

            if (username.equals(validUsername)
                    && password.equals(validPassword)) {
                System.out.println(username + " -> Login Successful");
            } else {
                System.out.println(username + " -> Access Denied");
            }
        }
    }
}
