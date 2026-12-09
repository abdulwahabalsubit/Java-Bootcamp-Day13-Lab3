import java.util.Arrays;
import java.util.List;

public class User {
    private String username;
    private String email;
    private Media[] purchaseMediaList;
    private Media[] shoppingCart;

    public User() {
    }

    public User(String email, String username) {
        this.email = email;
        this.username = username;
    }
    public User(String username, Media[] purchaseMediaList, Media[] shoppingCart) {
        this.username = username;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
    }
    public User(String email, Media[] purchaseMediaList, Media[] shoppingCart, String username) {
        this.email = email;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public Media[] getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(Media[] purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public Media[] getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(Media[] shoppingCart) {
        this.shoppingCart = shoppingCart;
    }


    public void addToCart(Media media) {
        int cartCount=0;
        Media mediaCart[] = new Media[3];
        for (int i = 0; i < 3; i++) {
            mediaCart[i]=media;
            cartCount ++;
        }
        setShoppingCart(mediaCart);


    }

    public void removeFromCart(Media media) {

    }

    public void checkOut() {

    }


    @Override
    public String toString() {
        return "User{" +
                "email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", purchaseMediaList=" + Arrays.toString(purchaseMediaList) +
                ", shoppingCart=" + Arrays.toString(shoppingCart) +
                '}';
    }
}
