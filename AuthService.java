import java.io.*;

public class AuthService {
    // Register - users.txt file e save hoy
    public void register(String user, String pass) {
        try {
            FileWriter fw = new FileWriter("users.txt", true);
            fw.write(user + "," + pass + "\n");
            fw.close();
            System.out.println("Register Done!");
        } catch (Exception e) {
            System.out.println("Error!");
        }
    }

    // Login - file theke check kore
    public boolean login(String user, String pass) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("users.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.equals(user + "," + pass)) {
                    br.close();
                    return true;
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No user found! Age Register koro.");
        }
        return false;
    }
}