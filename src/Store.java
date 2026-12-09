import java.util.Arrays;
import java.util.List;

public class Store {
    private User[] user;
    private Media[] media;
    private int userCount = 0;
    private int mediaCount = 0;


    public Store() {
    }

    public Store(Media[] media) {
        Media mediaInit[] = new Media[50];
        this.media = media;
    }

    public Store(User[] user) {
        User userInit[] = new User[50];
        this.user = user;
    }

    public Media[] getMedia() {
        return media;
    }

    public void setMedia(Media[] media) {
        this.media = media;

    }

    public User[] getUser() {
        return user;
    }

    public void setUser(User[] user) {
        this.user = user;
    }

    public void addUser(User user) {
        for (int i = 0; i < this.user.length; i++) {
            this.user[i] = user;
            userCount++;
        }
    }

    public User[] displayUsers(User[] user) {
        return user;
    }

    public void addMedia(Media media) {
        for (int i = 0; i < this.media.length; i++) {
            this.media[i] = media;
            mediaCount++;
        }
    }

    public Media[] displayMedia() {
        for (int i = 0; i < 3; i++) {
            System.out.println(getMedia()[i]);
        }
        return media;
    }

    public Book searchBook(Book title) {
        return title;
    }


    @Override
    public String toString() {
        return "User{" +
                "media=" + Arrays.toString(media) +
                ", user=" + Arrays.toString(user) +
                '}';
    }
}
