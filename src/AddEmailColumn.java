import java.sql.Connection;
import java.sql.Statement;

public class AddEmailColumn {

    public static void main(String[] args) {

        try (
                Connection conn = Database.getConnection();
                Statement stmt = conn.createStatement()) {

            stmt.execute("""
                    ALTER TABLE Users
                    ADD COLUMN Email TEXT
                    """);

            System.out.println("Email column added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}