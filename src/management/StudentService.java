package management;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private int idCount = 0;

    public void addStudent(String name, String course) {
        Student s = new Student(idCount++, name, course);
        students.add(s);
        System.out.println(" Student added successfully! ID: " + (idCount - 1));
    }

    public void viewAllStudent() {
        if (students.isEmpty()) {
            System.out.println(" No students found!");
        } else {
            System.out.println("\n All Students (" + students.size() + "):");
            for (Student s : students) {
                System.out.println(s);
            }
        }
        System.out.println();
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println(" Found: " + s);
                return;
            }
        }
        System.out.println(" Student not found!");
    }

    public void deleteStudent(int id) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                System.out.println(" Student deleted! ID: " + id);
                return;
            }
        }
        System.out.println(" Student not found!");
    }
}
