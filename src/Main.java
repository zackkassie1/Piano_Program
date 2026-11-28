public class Main {
    public static void main(String[] args) {
        SongLibrary songLibrary = new SongLibrary();
        songLibrary.loadSongs();

        while (true) {
            IO.println();
            IO.println("===== Piano Program =====");
            IO.println("1. View all songs");
            IO.println("2. Search by title");
            IO.println("3. Filter by difficulty");
            IO.println("4. Exit");

            String choice = IO.readln("Enter your choice: ");
            switch (choice) {
                case "1":
                    songLibrary.displaySongs();
                    break;
                case "2":
                    String title = IO.readln("Enter the song title to search: ");
                    songLibrary.searchByTitle(title);
                    break;
                case "3":
                    String difficulty = IO.readln("Enter the difficulty level (Easy, Medium, Hard): ");
                    songLibrary.filterByDifficulty(difficulty);
                    break;
                case "4":
                    IO.println("Exiting the program. Goodbye!");
                    return;
                default:
                    IO.println("Invalid choice. Please try again.");
            }
        }
    }

}
