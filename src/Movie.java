import java.util.ArrayList;
import java.util.List;

public class Movie extends Media{
    private int duration;

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch (User user){
        user.getPurchasedMedia().add(this);


    }

    public void recommendSimilarMovies(List<Movie> catalog) {
        System.out.println("Similar movies to " + getTitle() + ":");
        for (Movie m : catalog) {
            if (m.getAuteur().equals(getAuteur()) && !m.getTitle().equals(getTitle())) {
                System.out.println("- " + m.getTitle());
            }
        }
    }

    @Override
    public String getMediaType(){
        return duration>=120 ? "Long Movie" : "Movie";
    }

    //this?
    @Override
    public String toString() {
        return super.toString() + ", duration=" + duration;
    }


}
