package StudentManagement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        System.out.println(" Welcome to Student Record Management System ");

        do {
            System.out.println("\n Menu:");
            System.out.println("1️ Add Student");
            System.out.println("2️ View Students");
            System.out.println("3️ Update Student");
            System.out.println("4️ Delete Student");
            System.out.println("5️ Exit");
            System.out.print(" Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print(" Enter name: ");
                    String name = sc.nextLine();
                    System.out.print(" Enter marks: ");
                    double marks = sc.nextDouble();
                    manager.addStudent(name, marks);
                    break;
                case 2:
                    manager.viewStudents();
                    break;
                case 3:
                    System.out.print(" Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print(" New name: ");
                    String newName = sc.nextLine();
                    System.out.print(" New marks: ");
                    double newMarks = sc.nextDouble();
                    manager.updateStudent(updateId, newName, newMarks);
                    break;
                case 4:
                    System.out.print(" Enter ID to delete: ");
                    int deleteId = sc.nextInt();
                    manager.deleteStudent(deleteId);
                    break;
                case 5:
                    System.out.println(" Exiting... Thank you!");
                    break;
                default:
                    System.out.println("❗ Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
