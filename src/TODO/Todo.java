package TODO;
import java.sql.*;
import java.util.Scanner;

public class Todo {

    static final String URL = "jdbc:mysql://localhost:3306/tododb";
    static final String USER = "root";
    static final String PASS = ""; // update if you have password

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- To-Do List ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Delete Task");
            System.out.println("4. View All Tasks");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addTask(sc);
                case 2 -> markTaskDone(sc);
                case 3 -> deleteTask(sc);
                case 4 -> viewTasks();
                case 5 -> {
                    System.out.println("Exit Successful");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }


    // ADD TASK
    static void addTask(Scanner sc) {
        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "INSERT INTO tasks(title) VALUES (?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.executeUpdate();
            System.out.println("Task added!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    // MARK TASK AS DONE
    static void markTaskDone(Scanner sc) {
        viewTasks();
        System.out.print("Enter task ID to mark as done: ");
        int id = sc.nextInt();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "UPDATE tasks SET status='done' WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task marked as done!");
            else System.out.println("Task not found!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    // DELETE TASK
    static void deleteTask(Scanner sc) {
        viewTasks();
        System.out.print("Enter task ID to delete: ");
        int id = sc.nextInt();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "DELETE FROM tasks WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task deleted!");
            else System.out.println("Task not found!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    // VIEW ALL TASKS
    static void viewTasks() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "SELECT * FROM tasks";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n--- Tasks ---");
            while (rs.next()) {
                String status = rs.getString("status").equals("done") ? "[X]" : "[ ]";
                System.out.println(status + " " + rs.getInt("id") + ". " + rs.getString("title"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
