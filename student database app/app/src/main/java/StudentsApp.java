import java.sql.*;
import java.time.LocalDate;

public class StudentsApp {
    private static final String URL  = "jdbc:postgresql://localhost:5432/studentdb";
    private static final String USER = "postgres";
    private static final String PASS = "your_password_here";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Connected.");

            // 1) READ
            getAllStudents(conn);

            // 2) CREATE
             int newId = addStudent(conn, "Jack", "Dunlop", "jdunlop@example.com", LocalDate.parse("2023-09-03"));

            // 3) UPDATE
             updateStudentEmail(conn, newId, "jack.dunlop@example.com");

            // 4) DELETE
            deleteStudent(conn, newId);

            // read again to show changes
             getAllStudents(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // getAllStudents(): Retrieves and displays all records from the students table
    public static void getAllStudents(Connection conn) throws SQLException {
        String sql = "SELECT student_id, first_name, last_name, email, enrollment_date FROM students ORDER BY student_id";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("=== getAllStudents() ===");
            while (rs.next()) {
                System.out.printf("#%d | %s %s | %s | %s%n",
                        rs.getInt("student_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        String.valueOf(rs.getDate("enrollment_date")));
            }
            System.out.println();
        }
    }

    // addStudent(first_name, last_name, email, enrollment_date): Inserts a new student record into the students table
    public static int addStudent(Connection conn, String firstName, String lastName, String email, LocalDate enrollmentDate) throws SQLException {
        String sql = "INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?) RETURNING student_id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            if (enrollmentDate != null) {
                ps.setDate(4, Date.valueOf(enrollmentDate));
            } else {
                ps.setNull(4, Types.DATE);
            }
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                int newId = rs.getInt(1);
                System.out.println("Inserted student_id=" + newId);
                return newId;
            }
        }
    }

    // updateStudentEmail(student_id, new_email): Updates the email address for a student with the specified student_id
    public static void updateStudentEmail(Connection conn, int studentId, String newEmail) throws SQLException {
        String sql = "UPDATE students SET email = ? WHERE student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newEmail);
            ps.setInt(2, studentId);
            int rows = ps.executeUpdate();
            System.out.println("Updated rows: " + rows);
        }
    }

    // deleteStudent(student_id): Deletes the record of the student with the specified student_id
    public static void deleteStudent(Connection conn, int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            int rows = ps.executeUpdate();
            System.out.println("Deleted rows: " + rows);
        }
    }
}
