import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService auth = new AuthService();

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Open GUI Directly");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter Username: ");
                String user = scanner.nextLine();
                System.out.print("Enter Password: ");
                String pass = scanner.nextLine();

                if (auth.login(user, pass)) {
                    System.out.println("Login successful!");
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        new StudentGUI().setVisible(true);
                    });
                    break;
                } else {
                    System.out.println("Wrong username or password!");
                }
            } 
            else if (choice == 2) {
                System.out.print("Choose Username: ");
                String user = scanner.nextLine();
                System.out.print("Choose Password: ");
                String pass = scanner.nextLine();

                auth.register(user, pass);
                System.out.println("Registration successful! Now login.");
            }
            else if (choice == 3) {
                new StudentGUI().setVisible(true);
                break;
            }
            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}
