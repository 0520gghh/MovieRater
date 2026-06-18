import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:data/movierater.db";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void createTables() {

        String usersTable = """
                CREATE TABLE IF NOT EXISTS Users(
                UserID INTEGER PRIMARY KEY,
                Age INTEGER
                );
                """;

        String movieTable = """
                CREATE TABLE IF NOT EXISTS Movie(
                MovieID INTEGER PRIMARY KEY,
                Title TEXT,
                ReleaseYear INTEGER,
                Director TEXT,
                Genre TEXT
                );
                """;

        String viewingHabitTable = """
                CREATE TABLE IF NOT EXISTS ViewingHabit(
                ViewingHabitID INTEGER PRIMARY KEY AUTOINCREMENT,
                UserID INTEGER,
                MovieID INTEGER,
                MinutesWatched INTEGER,
                FOREIGN KEY(UserID) REFERENCES Users(UserID),
                FOREIGN KEY(MovieID) REFERENCES Movie(MovieID)
                );
                """;

        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement()) {

            stmt.execute(usersTable);
            stmt.execute(movieTable);
            stmt.execute(viewingHabitTable);

            System.out.println("Tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void importCSV() {

        try {

            Connection conn = getConnection();

            BufferedReader br = new BufferedReader(
                    new FileReader("data/movie_habits.csv"));

            String line = br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int userID = Integer.parseInt(data[0]);
                int age = Integer.parseInt(data[1]);
                int movieID = Integer.parseInt(data[2]);
                String title = data[3];
                int releaseYear = Integer.parseInt(data[4]);
                String director = data[5];
                String genre = data[6];
                int minutesWatched = Integer.parseInt(data[7]);

                PreparedStatement userStmt =
                        conn.prepareStatement(
                                "INSERT OR IGNORE INTO Users VALUES (?,?)");

                userStmt.setInt(1, userID);
                userStmt.setInt(2, age);
                userStmt.executeUpdate();

                PreparedStatement movieStmt =
                        conn.prepareStatement(
                                "INSERT OR IGNORE INTO Movie VALUES (?,?,?,?,?)");

                movieStmt.setInt(1, movieID);
                movieStmt.setString(2, title);
                movieStmt.setInt(3, releaseYear);
                movieStmt.setString(4, director);
                movieStmt.setString(5, genre);
                movieStmt.executeUpdate();

                PreparedStatement viewingStmt =
                        conn.prepareStatement(
                                "INSERT INTO ViewingHabit(UserID,MovieID,MinutesWatched) VALUES (?,?,?)");

                viewingStmt.setInt(1, userID);
                viewingStmt.setInt(2, movieID);
                viewingStmt.setInt(3, minutesWatched);
                viewingStmt.executeUpdate();
            }

            br.close();

            System.out.println("CSV imported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}