public class Main {
    public static void main(String[] args) {
        SongLibrary songLibrary = new SongLibrary();
        songLibrary.loadSongs();

        String title = IO.readln("Enter song title: ");
        songLibrary.searchByTitle(title);
    }

}
