import java.util.ArrayList;
import java.util.List;

public class Music extends Media{
    private String artist;

    public Music(String title, String artist, String ISBN, double price) {
        super(title, artist, ISBN, price);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    //idk maybe???
    public void listen(User user){
        user.getPurchasedMedia().add(this);

    }

    public void generatePlaylist(List<Music> catalog) {
        System.out.println("Playlist of " + artist + ":");
        for (Music m : catalog) {
            if (m.artist.equals(this.artist))
                System.out.println("- " + m.getTitle());
        }
    }

    @Override
    public String getMediaType(){
        return getPrice()>=10 ? "Premium Music" : "Music";
    }

    //??
    @Override
    public String toString() {
        return super.toString() + ", artist='" + artist + "'";
    }
}




