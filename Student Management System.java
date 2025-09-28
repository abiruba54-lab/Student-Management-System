package src;

import java.util.Scanner;
import java.util.ArrayList;

class Student {
    int id;
    String name;
    int age;
    String grade;

    public Student(int id, String name, int age, String grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("NAME: " + name);
        System.out.println("AGE: " + age);
        System.out.println("GRADE: " + grade);
        System.out.println("----------------------");
    }
}

public class code3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Delete student by ID");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = s.nextInt();
            s.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter Name: ");
                    String name = s.nextLine();
                    System.out.print("Enter Age: ");
                    int age = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = s.nextLine();

                    students.add(new Student(id, name, age, grade));
                    System.out.println("Student added successfully");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (Student st : students) {
                            st.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = s.nextInt();
                    boolean found = false;
                    for (Student st : students) {
                        if (st.id == searchId) {
                            System.out.println("Student Found:");
                            st.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = s.nextInt();
                    boolean removed = false;
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).id == deleteId) {
                            students.remove(i);
                            System.out.println("Student deleted successfully!");
                            removed = true;
                            break;
                        }
                    }
                    if (!removed) {
                        System.out.println("Student with ID " + deleteId + " not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting");
                    s.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
