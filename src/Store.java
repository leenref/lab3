import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<User> users = new ArrayList<>();
    private List<Media> mediaList = new ArrayList<>();


    public List<Media> getMediaList() {
        return mediaList;
    }

    public void setMediaList(List<Media> mediaList) {
        this.mediaList = mediaList;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> user) {
        this.users = user;
    }


    public void addUser(User user){
        users.add(user);

    }
    public List<User> displayUsers(){
        return users;
    }
    public void addMedia(Media media){
        mediaList.add(media);

    }

    public List<Media> displayMedia(){
        return mediaList;

    }


    public Book searchBook(String title){
        for (Media m : mediaList)
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title))
                return (Book) m;
        return null;
    }
}
