import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String email;
    private List<Media> purchasedMedia = new ArrayList<>();
    private List<Media> shoppingCart = new ArrayList<>();

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public List<Media> getPurchasedMedia() {
        return purchasedMedia;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public void setPurchaseMediaList(List<Media> purchaseMediaList) {
        this.purchasedMedia = purchaseMediaList;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media){
        shoppingCart.add(media);

    }
    public void removeFromCart(Media media){
        shoppingCart.remove(media);

    }

    public void checkOut(){
        for (Media m : shoppingCart) {
            purchasedMedia.add(m);

            if (m instanceof Book) {
                ((Book) m).purchase(this);
            }
        }
        shoppingCart.clear();

    }


}
