import java.io.*;
import java.util.*;

public class UserStorageSystem {

    static final String FILE_NAME = "users.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- USER DATA STORAGE SYSTEM ---");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Login");
            System.out.println("4. Delete User");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> addUser();
                    case 2 -> viewUsers();
                    case 3 -> login();
                    case 4 -> deleteUser();
                    case 5 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
    }

    // Add User
    static void addUser() throws IOException {
        int id = generateId();
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(id + "," + username + "," + password + "\n");
        fw.close();

        System.out.println("User added successfully!");
    }

    // View Users
    static void viewUsers() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No users found.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        System.out.println("\nID\tUsername");
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            System.out.println(data[0] + "\t" + data[1]);
        }
        br.close();
    }

    // Login
    static void login() throws IOException {
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[1].equals(username) && data[2].equals(password)) {
                System.out.println("Login successful!");
                br.close();
                return;
            }
        }
        br.close();
        System.out.println("Invalid credentials.");
    }

    // Delete User
    static void deleteUser() throws IOException {
        System.out.print("Enter user ID to delete: ");
        int userId = sc.nextInt();
        sc.nextLine();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        FileWriter fw = new FileWriter(tempFile);
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (Integer.parseInt(data[0]) != userId) {
                fw.write(line + "\n");
            }
        }

        br.close();
        fw.close();

        inputFile.delete();
        tempFile.renameTo(inputFile);

        System.out.println("User deleted (if ID existed).");
    }

    // Generate ID
    static int generateId() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return 1;

        BufferedReader br = new BufferedReader(new FileReader(file));
        int id = 0;
        while (br.readLine() != null) id++;
        br.close();
        return id + 1;
    }
}
