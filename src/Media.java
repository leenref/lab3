public class Media {
    private String title;
    private String auteur;
    private String ISBN;
    private double price;

    public Media(String title, String auteur, String ISBN, double price) {
        this.title = title;
        this.auteur = auteur;
        this.ISBN = ISBN;
        this.price = price;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    public void setPrice(double price){
        this.price=price;

    }

    public String getTitle(){
        return title;
    }

    public String getAuteur() {
        return auteur;
    }

    public double getPrice() {
        return price;
    }

    //do this:
    public String getMediaType(){
        return "Media";
    }

    @Override
    public String toString() {
        return getMediaType() + ": " + title + " by " + auteur + " (ISBN: " + ISBN + "), Price: " + price;
    }
}
