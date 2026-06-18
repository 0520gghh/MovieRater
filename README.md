# MovieRater

## Introduction

MovieRater is a Java application that stores movie viewing information in an SQLite database.

The program imports movie viewing data from a CSV file and allows users to perform various database operations through a menu-driven interface.

---

## Technologies Used

- Java 17
- SQLite
- SQLite JDBC Driver
- Visual Studio Code

---

## Database Structure

### Users Table

| Column | Type |
|----------|----------|
| UserID | INTEGER |
| Age | INTEGER |
| Email | TEXT |

### Movie Table

| Column | Type |
|----------|----------|
| MovieID | INTEGER |
| Title | TEXT |
| ReleaseYear | INTEGER |
| Director | TEXT |
| Genre | TEXT |

### ViewingHabit Table

| Column | Type |
|----------|----------|
| ViewingHabitID | INTEGER |
| UserID | INTEGER |
| MovieID | INTEGER |
| MinutesWatched | INTEGER |

---

## How to Run the Program

1. Open the project in Visual Studio Code.
2. Ensure Java 17 is installed.
3. Ensure the SQLite JDBC driver is added to Referenced Libraries.
4. Place the dataset file inside the `data` folder.
5. Run `Main.java`.
6. The menu will appear in the terminal.

---

## Functionalities

### 1. Add User

Adds a new user to the Users table.

Input:
- User ID
- Age

### 2. Show Viewing Habits

Displays all movies watched by a selected user and the number of minutes watched.

Input:
- User ID

### 3. Update Movie Title

Updates the title of an existing movie.

Input:
- Movie ID
- New Movie Title

### 4. Delete Viewing Habit

Deletes a viewing habit record from the database.

Input:
- User ID and Movie ID

### 5. Mean Age

Calculates and displays the average age of all users stored in the database.

### 6. Users Who Watched Specific Movie

Displays the number of users who watched a selected movie.

Input:
- Movie ID

### 7. Total Minutes Watched

Calculates the total number of minutes watched across all viewing habits.

### 8. Users Who Watched More Than One Movie

Displays the number of users who watched more than one distinct movie.

### 9. Add Email Column

Run `AddEmailColumn.java` to add an Email column to the Users table.

SQL command used:

```sql
ALTER TABLE Users
ADD COLUMN Email TEXT;
```

---

## Dataset

The dataset is stored in:

```
data/movie_habits.csv
```

Dataset columns:

- UserID
- Age
- MovieID
- Title
- ReleaseYear
- Director
- Genre
- MinutesWatched

---

## Notes

- SQLite is used as the database management system.
- The SQLite JDBC driver is required for database connectivity.
- The CSV file is imported into the SQLite database.
- The application uses SQL queries to perform CRUD operations and statistical calculations.

---

## Author

Angelina

Software Engineering Assignment 2