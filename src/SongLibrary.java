import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class SongLibrary {
    private ArrayList<Song> songs;

    public SongLibrary() {
        songs = new ArrayList<>();
    }

    public void loadSongs() {
        songs.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("data/songs.csv"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                String title = values[0];
                String artist = values[1];
                String difficulty = values[2];
                String link = values[3];
                Song song = new Song(title, artist, difficulty, link);
                songs.add(song);
                IO.println(song.toString());
            }
            IO.println(songs.size());

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
