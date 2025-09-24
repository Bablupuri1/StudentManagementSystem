package StudentManagement;
import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    public void addStudent(String name, double marks) {
        Student student = new Student(nextId++, name, marks);
        students.add(student);
        System.out.println(" Added: " + student);
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println(" No student records found.");
            return;
        }
        System.out.println(" Student Records:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void updateStudent(int id, String name, double marks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(name);
                s.setMarks(marks);
                System.out.println(" Updated: " + s);
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println(" Deleted: " + s);
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }
}
