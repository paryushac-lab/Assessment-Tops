
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoginLogger {

    public static void main(String[] args) {

        String validUsername = "admin";
        String validPassword = "admin123";

        // Test Login Data
        String[][] testUsers = {
            {"admin", "admin123"},
            {"user1", "pass123"},
            {"admin", "wrongpass"},
            {"testuser", "test123"}
        };

        DateTimeFormatter formatter
                = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (BufferedWriter writer
                = new BufferedWriter(new FileWriter("results.txt"))) {

            writer.write("===== Login Execution Results =====");
            writer.newLine();

            for (String[] user : testUsers) {

                String username = user[0];
                String password = user[1];

                String status;

                if (username.equals(validUsername)
                        && password.equals(validPassword)) {
                    status = "PASS";
                } else {
                    status = "FAIL";
                }

                String timestamp
                        = LocalDateTime.now().format(formatter);

                String logEntry
                        = timestamp
                        + " | Username: " + username
                        + " | Status: " + status;

                writer.write(logEntry);
                writer.newLine();

                System.out.println(logEntry);
            }

            System.out.println("\nResults successfully written to results.txt");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
