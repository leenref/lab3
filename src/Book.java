import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private int stock;
    private List<Review> reviews = new ArrayList<>();

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }


    public void addReview(Review r){
        reviews.add(r);

    }
    public double getAverageRating(){
        if (reviews.isEmpty()) return 0;
        double sum = 0;
        for (Review r : reviews) sum += r.getRating();
        return sum / reviews.size();
    }

    public void purchase(User user){
        if (stock > 0) {
            stock--;
            //user.getPurchaseMediaList().add(this);
        }
//        else {
//
//        }

    }
    private boolean isBestSeller(){
        return getAverageRating() >= 4.5;
    }
    public void restock(int quantity){
        stock += quantity;
    }

    @Override
    public String getMediaType(){
        return getAverageRating()>=4.5 ? "Best selling book" : "Book";
    }

    @Override
    public String toString() {
        return getMediaType() + ": " + getTitle() + "Stock: " + stock + "Rating: " + getAverageRating();
    }




}

