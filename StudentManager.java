import java.sql.*;

public class StudentManager {

    Connection con;

    public StudentManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "Srav@123"
            );

            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Student
    void addStudent(Student student) {
        try {
            String sql = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, student.id);
            ps.setString(2, student.name);
            ps.setInt(3, student.age);

            ps.executeUpdate();
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Students
    void displayStudents() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Age : " + rs.getInt("age"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Student
    void searchStudent(int id) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM students WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Age : " + rs.getInt("age"));
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Student
    void updateStudent(int id, String name, int age) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE students SET name=?, age=? WHERE id=?"
            );

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student updated successfully!");
            else
                System.out.println("Student not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    void deleteStudent(int id) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM students WHERE id=?"
            );

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student deleted successfully!");
            else
                System.out.println("Student not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}