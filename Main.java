import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        StudentManager m = new StudentManager();

        // Login / Register Menu
        while (true) {
            System.out.println("\n--- Welcome ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int c = sc.nextInt(); sc.nextLine();

            if (c == 1) {
                System.out.println("--- Register (0 dile Back) ---");
                System.out.print("Username (0 for Back): ");
                String u = sc.nextLine();
                if (u.equals("0")) {
                    System.out.println("Back gelam...");
                    continue;
                }
                System.out.print("Password: ");
                String p = sc.nextLine();
                auth.register(u, p);
            } else if (c == 2) {
                System.out.println("--- Login (0 dile Back) ---");
                System.out.print("Username (0 for Back): ");
                String u = sc.nextLine();
                if (u.equals("0")) {
                    System.out.println("Back gelam...");
                    continue;
                }
                System.out.print("Password: ");
                String p = sc.nextLine();
                if (auth.login(u, p)) {
                    break;
                } else {
                    System.out.println("Wrong login!");
                }
            } else {
                return;
            }
            System.out.println("Press Enter for Back...");
            sc.nextLine();
        }

        // Student Menu
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add");
            System.out.println("2. View All");
            System.out.println("3. Search by ID");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Logout (Back)");
            System.out.println("7. Open GUI Mode");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.println("--- Add Student (0 dile Back) ---");
                System.out.print("ID (0 for Back): "); int id = sc.nextInt(); sc.nextLine();
                if (id == 0) { System.out.println("Back gelam..."); continue; }
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("CGPA: "); double cg = sc.nextDouble(); sc.nextLine();
                m.addStudent(id, name, cg);
            } else if (ch == 2) {
                m.viewAll();
            } else if (ch == 3) {
                System.out.println("--- Search (0 dile Back) ---");
                System.out.print("ID (0 for Back): "); int id = sc.nextInt(); sc.nextLine();
                if (id == 0) { System.out.println("Back gelam..."); continue; }
                m.search(id);
            } else if (ch == 4) {
                System.out.println("--- Update (0 dile Back) ---");
                System.out.print("ID (0 for Back): "); int id = sc.nextInt(); sc.nextLine();
                if (id == 0) { System.out.println("Back gelam..."); continue; }
                System.out.print("New Name: "); String n = sc.nextLine();
                System.out.print("New CGPA: "); double cg = sc.nextDouble(); sc.nextLine();
                m.update(id, n, cg);
            } else if (ch == 5) {
                System.out.println("--- Delete (0 dile Back) ---");
                System.out.print("ID (0 for Back): "); int id = sc.nextInt(); sc.nextLine();
                if (id == 0) { System.out.println("Back gelam..."); continue; }
                m.delete(id);
            } else if (ch == 6) {
                System.out.println("Logout hoye Back gelam...");
                main(null);
                return;
          } else if (ch == 7) {
    System.out.println("Opening GUI...");
   
    continue;
            } else if (ch == 0) {
                break;
            }
            System.out.println("Press Enter for Back...");
            sc.nextLine();
        }
    }
}