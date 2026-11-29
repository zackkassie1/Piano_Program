// Represents a song with its title, artist, difficulty, and link.
public class Song {
    private String title;
    private String artist;
    private String difficulty;
    private String link;

    public Song(String title, String artist, String difficulty, String link) {
        this.title = title;
        this.artist = artist;
        this.difficulty = difficulty;
        this.link = link;

    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getLink() {
        return link;
    }

    @Override
    public String toString() {
        return "\nTitle: " + title + "\nArtist: " + artist + "\nDifficulty: " +
                difficulty + "\nLink: " + link;
    }

}