import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Database.createTables();
        //Database.importCSV();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {

                System.out.println("\n===== MOVIERATER =====");
                System.out.println("1. Add User");
                System.out.println("2. Show Viewing Habits");
                System.out.println("3. Update Movie Title");
                System.out.println("4. Delete Viewing Habit");
                System.out.println("5. Mean Age");
                System.out.println("6. Users Who Watched Specific Movie");
                System.out.println("7. Total Minutes Watched");
                System.out.println("8. Users Who Watched More Than One Movie");
                System.out.println("9. Exit");

                System.out.print("Choose option: ");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        MovieRaterFunctions.addUser();
                        break;

                    case 2:
                        MovieRaterFunctions.showViewingHabits();
                        break;

                    case 3:
                        MovieRaterFunctions.updateMovieTitle();
                        break;

                    case 4:
                        MovieRaterFunctions.deleteViewingHabit();
                        break;

                    case 5:
                        MovieRaterFunctions.meanAge();
                        break;

                    case 6:
                        MovieRaterFunctions.usersWhoWatchedMovie();
                        break;

                    case 7:
                        MovieRaterFunctions.totalMinutesWatched();
                        break;

                    case 8:
                        MovieRaterFunctions.usersWithMoreThanOneMovie();
                        break;

                    case 9:
                        System.out.println("Goodbye!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }
}