import java.util.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student\n2. View Student\n3. View All Students\n4. Update Student\n5. Delete Student\n6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Course: ");
                        String course = sc.nextLine();
                        dao.addStudent(new Student(0, name, email, course));
                        System.out.println("Student added!");
                        break;
                    case 2:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        Student s = dao.getStudent(id);
                        if (s != null)
                            System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getCourse());
                        else
                            System.out.println("Student not found!");
                        break;
                    case 3:
                        List<Student> students = dao.getAllStudents();
                        for (Student st : students)
                            System.out.println(st.getId() + " " + st.getName() + " " + st.getEmail() + " " + st.getCourse());
                        break;
                    case 4:
                        System.out.print("Enter ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String uname = sc.nextLine();
                        System.out.print("New Email: ");
                        String uemail = sc.nextLine();
                        System.out.print("New Course: ");
                        String ucourse = sc.nextLine();
                        dao.updateStudent(new Student(uid, uname, uemail, ucourse));
                        System.out.println("Student updated!");
                        break;
                    case 5:
                        System.out.print("Enter ID: ");
                        int did = sc.nextInt();
                        sc.nextLine();
                        dao.deleteStudent(did);
                        System.out.println("Student deleted!");
                        break;
                    case 6:
                        System.out.println("Exiting.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}