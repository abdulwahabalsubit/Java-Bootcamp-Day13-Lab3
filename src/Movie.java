import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {
    private int duration;

    public Movie() {
    }

    public Movie(int duration) {
        this.duration = duration;
    }

    public Movie(String auteur, String ISBN, double price, String title, int duration) {
        super(auteur, ISBN, price, title);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }


    public void watch(User user) {

    }

    public List<Movie> recommenSimilarMovies(List<Movie> movieCatalog) {

        List<Movie> recommenMovies = new ArrayList<>();
        for (Movie movie : movieCatalog)
            if (movie.getAuteur() == getAuteur())
                recommenMovies.add(movie);
        return recommenMovies;
    }

    @Override
    public String getMediaType() {
        String reate = "";
        if (duration >= 120)
            reate = "Long Movie";
        else
            reate = "Movie";
        return reate;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "duration=" + duration +
                '}';
    }
}
