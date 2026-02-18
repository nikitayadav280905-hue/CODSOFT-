import java.io.*;
import java.util.*;


class Student implements Serializable {
    private String name;
    private int rollNumber;
    private String grade;

    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String toString() {
        return "Roll No: " + rollNumber + ", Name: " + name + ", Grade: " + grade;
    }
}


public class StudentManagementSystemNikita {

    private static ArrayList<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        loadFromFile();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    removeStudent(sc);
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    displayStudents();
                    break;
                case 5:
                    editStudent(sc);
                    break;
                case 6:
                    saveToFile();
                    System.out.println("Data saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    private static void addStudent(Scanner sc) {
        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
                return;
            }

            System.out.print("Enter Roll Number: ");
            int roll = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Grade: ");
            String grade = sc.nextLine();
            if (grade.isEmpty()) {
                System.out.println("Grade cannot be empty!");
                return;
            }

            students.add(new Student(name, roll, grade));
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    
    private static void removeStudent(Scanner sc) {
        System.out.print("Enter Roll Number to remove: ");
        int roll = Integer.parseInt(sc.nextLine());

        students.removeIf(s -> s.getRollNumber() == roll);
        System.out.println("Student removed if existed.");
    }

  
    private static void searchStudent(Scanner sc) {
        System.out.print("Enter Roll Number to search: ");
        int roll = Integer.parseInt(sc.nextLine());

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("Student Found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    
    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    
    private static void editStudent(Scanner sc) {
        System.out.print("Enter Roll Number to edit: ");
        int roll = Integer.parseInt(sc.nextLine());

        for (Student s : students) {
            if (s.getRollNumber() == roll) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();
                if (!name.isEmpty()) {
                    s.setName(name);
                }

                System.out.print("Enter New Grade: ");
                String grade = sc.nextLine();
                if (!grade.isEmpty()) {
                    s.setGrade(grade);
                }

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    
    private static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    
    private static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}
