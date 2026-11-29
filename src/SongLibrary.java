import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;

public class SongLibrary {
    private ArrayList<Song> songs;
    private ArrayList<Song> savedSongs;

    public SongLibrary() {
        songs = new ArrayList<>();
        savedSongs = new ArrayList<>();
    }

    public void loadSongs() {
        songs.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("data/songs.csv"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length != 4) {
                    continue;
                }
                String title = values[0];
                String artist = values[1];
                String difficulty = values[2];
                String link = values[3];
                Song song = new Song(title, artist, difficulty, link);
                songs.add(song);
            }

        } catch (IOException e) {
            IO.println("Unable to load songs from file");
        }

    }

    public void filterByDifficulty(String difficulty) {
        if (difficulty == null || difficulty.isBlank()) {
            IO.println("Please enter a difficulty level.");
            return;
        }
        ArrayList<Song> filteredSongs = new ArrayList<>();
        for (Song song : songs) {
            if (song.getDifficulty().equalsIgnoreCase(difficulty)) {
                filteredSongs.add(song);
            }
        }
        if (filteredSongs.isEmpty()) {
            IO.println("No songs found with difficulty: " + difficulty);
            return;
        }
        IO.println(difficulty.toUpperCase() + " songs:");
        for (int i = 0; i < filteredSongs.size(); i++) {
            IO.println(filteredSongs.get(i).toString());
        }

    }

    public void searchByTitle(String title) {
        if (title == null || title.isBlank()) {
            IO.println("Please enter a song title.");
            return;
        }

        ArrayList<Song> filteredSongs = new ArrayList<>();
        for (Song song : songs) {
            if (song.getTitle().toLowerCase().contains(title.toLowerCase())) {
                filteredSongs.add(song);
            }
        }
        if (filteredSongs.isEmpty()) {
            IO.println("No songs found with title: " + title);
            return;
        }
        IO.println("Songs with title: " + title);
        for (int i = 0; i < filteredSongs.size(); i++) {
            IO.println(filteredSongs.get(i).toString());
        }
    }

    public void displaySongs() {
        if (songs.isEmpty()) {
            IO.println("No songs available.");
            return;
        }

        for (int i = 0; i < songs.size(); i++) {
            IO.println(songs.get(i).toString());
        }
    }

    public void saveSong(String title) {
        if (title == null || title.isBlank()) {
            IO.println("Add title");
            return;
        }
        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getTitle().equalsIgnoreCase(title)) {
                for (Song savedSong : savedSongs) {
                    if (savedSong.getTitle().equalsIgnoreCase(title)) {
                        IO.println("Song already saved: " + title);
                        return;
                    }
                }
                Song song = songs.get(i);
                savedSongs.add(song);
                writeSavedSongs();
                IO.println("Song saved: " + title);
                return;
            }
        }
        IO.println("Song not found: " + title);

    }

    public void displaySavedSongs() {
        if (savedSongs.isEmpty()) {
            IO.println("No saved songs.");
            return;
        }

        IO.println("Saved Songs:");
        for (int i = 0; i < savedSongs.size(); i++) {
            IO.println(savedSongs.get(i).toString());
        }
    }

    public void writeSavedSongs() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/saved_songs.csv"))) {
            for (Song song : savedSongs) {
                String line = song.getTitle() + "," + song.getArtist() + "," + song.getDifficulty() + ","
                        + song.getLink();
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            IO.println("Unable to write saved songs.");
        }
    }

    public void loadSavedSongs() {
        savedSongs.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("data/saved_songs.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length != 4) {
                    continue;
                }
                String title = values[0];
                String artist = values[1];
                String difficulty = values[2];
                String link = values[3];
                Song song = new Song(title, artist, difficulty, link);
                savedSongs.add(song);
            }
        } catch (FileNotFoundException e) {

        } catch (IOException e) {
            IO.println("Unable to load saved songs from file");
        }
    }

}