import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();
                students.add(new Student(id, name, marks));
                System.out.println("Student added!");

            } else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No students available.");
                } else {
                    for (Student s : students) {
                        s.display();
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter Student ID to update: ");
                int updateId = sc.nextInt();
                boolean found = false;

                for (Student s : students) {
                    if (s.id == updateId) {
                        sc.nextLine();
                        System.out.print("Enter new name: ");
                        s.name = sc.nextLine();
                        System.out.print("Enter new marks: ");
                        s.marks = sc.nextInt();
                        System.out.println(" Student updated!");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();
                Student toRemove = null;

                for (Student s : students) {
                    if (s.id == deleteId) {
                        toRemove = s;
                        break;
                    }
                }

                if (toRemove != null) {
                    students.remove(toRemove);
                    System.out.println(" Student deleted!");
                } else {
                    System.out.println("Student not found.");
                }

            } else if (choice == 5) {
                System.out.println("Thank you! Exiting...");
                break;

            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
