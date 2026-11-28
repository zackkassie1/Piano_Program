public class Main {
    public static void main(String[] args) {
        SongLibrary songLibrary = new SongLibrary();
        songLibrary.loadSongs();
        String difficulty = IO.readln("Enter difficulty: ");
        songLibrary.filterByDifficulty(difficulty);
    }

}
