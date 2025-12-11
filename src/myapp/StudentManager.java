package myapp;
import java.sql.*;
import java.util.Scanner;

public class StudentManager implements AutoCloseable {

    // --- CONFIG: change these to match your DB/user/password ---

	private static final String URL ="jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "appuser";
    private static final String PASS = "8179241791@#$Usa";
    // -----------------------------------------------------------

    private Connection conn;

    public StudentManager() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(URL, USER, PASS);
    }

    public void addStudent(String name, int age, String grade) throws SQLException {
        String sql = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, grade);
            ps.executeUpdate();
        }
    }

    public void viewStudents() throws SQLException {
        String sql = "SELECT id, name, age, grade FROM students ORDER BY id";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n-Student List-");
            boolean any = false;
            while (rs.next()) {
                any = true;
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String grade = rs.getString("grade");
                System.out.printf("%d | %s | %d | %s%n", id, name, age, grade);
            }
            if (!any) {
                System.out.println("(no students)");
            }
        }
    }

    public void updateStudent(int id, String name, int age, String grade) throws SQLException {
        String sql = "UPDATE students SET name = ?, age = ?, grade = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, grade);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("No student found with id " + id);
            }
        }
    }

    public void deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("No student found with id " + id);
            }
        }
    }

    @Override
    public void close() throws SQLException {
        if (conn != null && !conn.isClosed()) conn.close();
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             StudentManager app = new StudentManager()) {

            while (true) {
                System.out.println("\n1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit\n");
                System.out.print("Enter choice: ");

                int choice;
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a number (1-5).");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.print("\nEnter name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Enter age: ");
                        int age = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter grade: ");
                        String grade = sc.nextLine().trim();
                        app.addStudent(name, age, grade);
                        System.out.println("Student added successfully!");
                        break;

                    case 2:
                        app.viewStudents();
                        break;

                    case 3:
                        System.out.print("\nEnter student id to update: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter new name: ");
                        String name2 = sc.nextLine().trim();
                        System.out.print("Enter new age: ");
                        int age2 = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter new grade: ");
                        String grade2 = sc.nextLine().trim();
                        app.updateStudent(id, name2, age2, grade2);
                        break;

                    case 4:
                        System.out.print("\nEnter student id to delete: ");
                        int id2 = Integer.parseInt(sc.nextLine().trim());
                        app.deleteStudent(id2);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice. Enter 1–5.");
                }
            }

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL driver class not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database error:");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error:");
            e.printStackTrace();
        }
    }
}

