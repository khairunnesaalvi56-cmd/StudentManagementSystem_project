import java.io.*;
import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> list = new ArrayList<>();

    public StudentManager() {
        loadFromFile();
    }

    public void addStudent(int id, String name, double cgpa) {
        list.add(new Student(id, name, cgpa));
        saveToFile();
        System.out.println("Student Added!");
    }

    public void viewAll() {
        if (list.isEmpty()) System.out.println("No Student!");
        for (Student s : list) s.display();
    }

    public void search(int id) {
        for (Student s : list) {
            if (s.getId() == id) { s.display(); return; }
        }
        System.out.println("Not Found!");
    }

    public void update(int id, String name, double cgpa) {
        for (Student s : list) {
            if (s.getId() == id) {
                s.setName(name); s.setCgpa(cgpa);
                saveToFile();
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Not Found!");
    }

    public void delete(int id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                saveToFile();
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("Not Found!");
    }

    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter("students.txt");
            for (Student s : list) {
                fw.write(s.getId() + "," + s.getName() + "," + s.getCgpa() + "\n");
            }
            fw.close();
        } catch (Exception e) { }
    }

    public void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                list.add(new Student(Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2])));
            }
            br.close();
        } catch (Exception e) { }
    }
        public ArrayList<Student> getAllStudents() {
        return list;
    }
}