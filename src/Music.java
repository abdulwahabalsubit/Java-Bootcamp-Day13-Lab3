import java.util.List;

public class Music extends Media {
    private String artist;

    public Music() {
    }

    public Music(String artist) {
        this.artist = artist;
    }

    public Music(String auteur, String ISBN, double price, String title, String artist) {
        super(auteur, ISBN, price, title);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }


    public void listen(User user) {

    }

    public List<Music> generalPlayList(List<Music> musicCalalog) {
        return musicCalalog;
    }

    @Override
    public String getMediaType() {
        String reate = "";
        if (getPrice() >= 10)
            reate = "Premium Music";
        else
            reate = "Music";
        return reate;
    }

    @Override
    public String toString() {
        return "Music{" +
                "artist='" + artist + '\'' +
                '}';
    }
}
