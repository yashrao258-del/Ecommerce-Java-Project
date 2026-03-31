import java.io.*;

public class User {
    String name;

    public User(String name) {
        this.name = name;
    }

    public static User login(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.equals(username)) {
                    System.out.println("Login successful!");
                    return new User(username);
                }
            }
        } catch (IOException e) {
            System.out.println("No user file found, creating new user...");
        }

        // Register new user
        try (FileWriter fw = new FileWriter("users.txt", true)) {
            fw.write(username + "\n");
        } catch (IOException e) {
            System.out.println("Error saving user");
        }

        System.out.println("New user registered!");
        return new User(username);
    }
}