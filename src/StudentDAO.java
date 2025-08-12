import java.sql.*;
import java.util.*;

public class StudentDAO {
    public void addStudent(Student student) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, student.getName());
        stmt.setString(2, student.getEmail());
        stmt.setString(3, student.getCourse());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    public Student getStudent(int id) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM students WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Student student = null;
        if (rs.next()) {
            student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course")
            );
        }
        rs.close();
        stmt.close();
        conn.close();
        return student;
    }

    public List<Student> getAllStudents() throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM students";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<Student> students = new ArrayList<>();
        while (rs.next()) {
            Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course")
            );
            students.add(student);
        }
        rs.close();
        stmt.close();
        conn.close();
        return students;
    }

    public void updateStudent(Student student) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, student.getName());
        stmt.setString(2, student.getEmail());
        stmt.setString(3, student.getCourse());
        stmt.setInt(4, student.getId());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    public void deleteStudent(int id) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }
}
