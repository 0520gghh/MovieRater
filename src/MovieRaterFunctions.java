import java.sql.*;
import java.util.Scanner;

public class MovieRaterFunctions {

    static Scanner scanner = new Scanner(System.in);

    public static void addUser() {

        try {

            Connection conn = Database.getConnection();

            System.out.print("Enter User ID: ");
            int userID = scanner.nextInt();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();

            PreparedStatement stmt =
                    conn.prepareStatement(
                            "INSERT INTO Users(UserID, Age) VALUES (?, ?)");

            stmt.setInt(1, userID);
            stmt.setInt(2, age);

            stmt.executeUpdate();

            System.out.println("User added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showViewingHabits() {

        try {

            Connection conn = Database.getConnection();

            System.out.print("Enter User ID: ");
            int userID = scanner.nextInt();

            PreparedStatement stmt =
                    conn.prepareStatement("""
                        SELECT Movie.Title,
                               ViewingHabit.MinutesWatched
                        FROM ViewingHabit
                        JOIN Movie
                        ON ViewingHabit.MovieID = Movie.MovieID
                        WHERE ViewingHabit.UserID = ?
                    """);

            stmt.setInt(1, userID);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("Title")
                        + " - "
                        + rs.getInt("MinutesWatched")
                        + " minutes");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateMovieTitle() {

        try {

            Connection conn = Database.getConnection();

            System.out.print("Movie ID: ");
            int movieID = scanner.nextInt();

            scanner.nextLine();

            System.out.print("New Title: ");
            String title = scanner.nextLine();

            PreparedStatement stmt =
                    conn.prepareStatement(
                            "UPDATE Movie SET Title = ? WHERE MovieID = ?");

            stmt.setString(1, title);
            stmt.setInt(2, movieID);

            stmt.executeUpdate();

            System.out.println("Movie updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 
     */
    public static void deleteViewingHabit() {

        try {

            Connection conn = Database.getConnection();

            System.out.print("User ID: ");
            int userID = scanner.nextInt();

            System.out.println("Movie ID");
            int movieID = scanner.nextInt();

            PreparedStatement stmt =
                    conn.prepareStatement(
                            "DELETE FROM ViewingHabit WHERE UserID = ? AND MovieID = ?");

            stmt.setInt(1, userID);
            stmt.setInt(2, movieID);

           int rows = stmt.executeUpdate();

            System.out.println(rows + " viewing habit(s) deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void meanAge() {

        try {

            Connection conn = Database.getConnection();

            Statement stmt = conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT AVG(Age) AS AverageAge FROM Users");

            if (rs.next()) {

                System.out.println(
                        "Average Age: "
                        + rs.getDouble("AverageAge"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void usersWhoWatchedMovie() {

        try {

            Connection conn = Database.getConnection();

            System.out.print("Movie ID: ");
            int movieID = scanner.nextInt();

            PreparedStatement stmt =
                    conn.prepareStatement("""
                        SELECT COUNT(DISTINCT UserID)
                        AS TotalUsers
                        FROM ViewingHabit
                        WHERE MovieID = ?
                    """);

            stmt.setInt(1, movieID);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Users: "
                        + rs.getInt("TotalUsers"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void totalMinutesWatched() {

        try {

            Connection conn = Database.getConnection();

            Statement stmt = conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery("""
                        SELECT SUM(MinutesWatched)
                        AS TotalMinutes
                        FROM ViewingHabit
                    """);

            if (rs.next()) {

                System.out.println(
                        "Total Minutes Watched: "
                        + rs.getInt("TotalMinutes"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void usersWithMoreThanOneMovie() {

        try {

            Connection conn = Database.getConnection();

            Statement stmt = conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery("""
                        SELECT COUNT(*) AS TotalUsers
                        FROM (
                            SELECT UserID
                            FROM ViewingHabit
                            GROUP BY UserID
                            HAVING COUNT(DISTINCT MovieID) > 1
                        )
                    """);

            if (rs.next()) {

                System.out.println(
                        "Users with more than one movie: "
                        + rs.getInt("TotalUsers"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}