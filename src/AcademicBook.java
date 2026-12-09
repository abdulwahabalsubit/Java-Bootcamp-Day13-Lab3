import java.util.List;

public class AcademicBook extends Book {
    private String subject;

    public AcademicBook() {
    }

    public AcademicBook(String subject) {
        this.subject = subject;
    }
    public AcademicBook(String auteur, String ISBN, double price, String title, int stock, String subject) {
        super(auteur, ISBN, price, title, stock);
        this.subject = subject;
    }

    public AcademicBook( List<Review> reviews, int stock, String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getMediaType() {
        String reate = "";
        if (getAverageRating() >= 4.5)
            reate = "Bestselling AcademicBook";
        else
            reate = "AcademicBook";
        return reate;
    }

    @Override
    public String toString() {
        return "AcademicBook{" +
                "subject='" + subject + '\'' +
                '}';
    }
}
