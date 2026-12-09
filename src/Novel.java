import java.util.List;

public class Novel extends Book {
    private String genre;

    public Novel() {
    }

    public Novel(String genre) {
        this.genre = genre;
    }
    public Novel(String auteur, String ISBN, double price, String title,  int stock, String genre) {
        super(auteur, ISBN, price, title,  stock);
        this.genre = genre;
    }
    public Novel(String auteur, String ISBN, double price, String title, List<Review> reviews, int stock, String genre) {
        super(auteur, ISBN, price, title,  stock);
        this.genre = genre;
    }

    public Novel( List<Review> reviews, int stock, String genre) {

    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {
        String reate = "";
        if (getAverageRating() >= 4.5)
            reate = "Bestselling Novel";
        else
            reate = "Novel";
        return reate;
    }

    @Override
    public String toString() {
        return "Novel{" +
                "genre='" + genre + '\'' +
                '}';
    }
}
