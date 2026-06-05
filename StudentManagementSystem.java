import java.io.*;
import java.util.*;

class Student implements Serializable {
    String name;
    int rollNo;
    String grade;

    public Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public String toString() {
        return "Roll No: " + rollNo + " | Name: " + name + " | Grade: " + grade;
    }
}

public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.dat";
    static Scanner sc = new Scanner(System.in);

    // Load students from file
    public static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if(file.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
                students = (ArrayList<Student>) ois.readObject();
                ois.close();
            }
        } catch(Exception e) {
            System.out.println("No existing data found. Starting fresh.");
        }
    }

    // Save students to file
    public static void saveToFile() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(students);
            oos.close();
        } catch(Exception e) {
            System.out.println("Error saving data!");
        }
    }

    public static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(name, rollNo, grade));
        saveToFile();
        System.out.println("✅ Student added successfully!");
    }

    public static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int rollNo = sc.nextInt();
        boolean found = false;

        for(Student s : students) {
            if(s.rollNo == rollNo) {
                System.out.println("✅ Student Found:");
                System.out.println(s);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("❌ Student not found!");
    }

    public static void displayAllStudents() {
        if(students.isEmpty()) {
            System.out.println("❌ No students in database!");
            return;
        }
        System.out.println("\n======= ALL STUDENTS =======");
        for(Student s : students) {
            System.out.println(s);
        }
        System.out.println("============================");
    }

    public static void removeStudent() {
        System.out.print("Enter Roll Number to remove: ");
        int rollNo = sc.nextInt();
        boolean removed = false;

        for(int i = 0; i < students.size(); i++) {
            if(students.get(i).rollNo == rollNo) {
                students.remove(i);
                saveToFile();
                System.out.println("✅ Student removed successfully!");
                removed = true;
                break;
            }
        }
        if(!removed) System.out.println("❌ Student not found!");
    }

    public static void main(String[] args) {
        loadFromFile();
        System.out.println("📚 WELCOME TO CODSOFT STUDENT MANAGEMENT SYSTEM 📚");

        while(true) {
            System.out.println("\n======== MENU ========");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");
            System.out.println("======================");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1: addStudent(); break;
                case 2: searchStudent(); break;
                case 3: displayAllStudents(); break;
                case 4: removeStudent(); break;
                case 5: 
                    saveToFile();
                    System.out.println("🙏 Data saved! Thank you!");
                    sc.close();
                    return;
                default: System.out.println("❌ Invalid choice!");
            }
        }
    }