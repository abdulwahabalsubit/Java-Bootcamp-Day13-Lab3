import java.util.Arrays;
import java.util.List;

public class Book extends Media {
    private int stock;
    private Review[] reviews;

    public Book() {
    }

    public Book(Review[] reviews, int stock) {
        this.reviews = reviews;
        this.stock = stock;
    }

    public Book(String auteur, String ISBN, double price, String title, int stock) {
        super(auteur, ISBN, price, title);
        this.reviews = reviews;
        this.stock = stock;
    }

    public Review[] getReviews() {
        return reviews;
    }

    public void setReviews(Review[] reviews) {
        this.reviews = reviews;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
// add in arrayl
    public void addReview(Review review) {
        System.out.println("User: " + review.getUsername() + " rate: " + review.getRating());

    }

    public double getAverageRating() {
        return 0;
    }

    public void purchase(User user) {


    }

    public boolean isBestSeller() {
        return true;
    }

    public void reStock(int quantity) {

    }

    @Override
    public String getMediaType() {
        String reate = "";
        if (getAverageRating() >= 4.5)
            reate = "Bestselling Book";
        else
            reate = "Book";
        return reate;
    }

    @Override
    public String toString() {
        return "Book{" +
                "reviews=" + reviews +
                ", stock=" + stock +
                '}';
    }
}
