public class Main {
    public static void main(String[] args) {
        // Loads the songs and saved songs.
        SongLibrary songLibrary = new SongLibrary();
        songLibrary.loadSongs();
        songLibrary.loadSavedSongs();

        // Keeps running until the user chooses to exit the program.
        while (true) {
            IO.println();
            IO.println("===== Piano Program =====");
            IO.println("1. View all songs");
            IO.println("2. Search by title");
            IO.println("3. Filter by difficulty");
            IO.println("4. Save a song");
            IO.println("5. View saved songs");
            IO.println("6. Exit");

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
                    String savedTitle = IO.readln("Enter the title of the song you want to save: ");
                    songLibrary.saveSong(savedTitle);
                    break;
                case "5":
                    songLibrary.displaySavedSongs();
                    break;
                case "6":
                    IO.println("Exiting the program. Goodbye!");
                    return;
                default:
                    IO.println("Invalid choice. Please try again.");
            }
        }
    }

}
