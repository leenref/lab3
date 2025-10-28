public class Novel extends Book{
    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int quantity, String genre) {
        super(title, auteur, ISBN, price, quantity);
        this.genre = genre;
    }


    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType(){
        return super.getAverageRating()>=4.5 ? "Best Novel" : "Novel";
    }

    @Override
    public String toString() {
        return getMediaType() + ": " + getTitle() + " (" + genre + ")";
    }

}
