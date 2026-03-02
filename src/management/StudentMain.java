package management;
import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();
                    service.addStudent(name, course);
                    break;

                case 2:
                    service.viewAllStudent();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    service.searchStudent(id);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    service.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println(" Thanks! Project ready for resume!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println(" Invalid choice! Try 1-5");
            }
        }
    }
}
