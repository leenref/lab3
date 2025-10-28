public class AcademicBook extends Book{
    public AcademicBook(String title, String auteur, String ISBN, double price, int quantity, String subject) {
        super(title, auteur, ISBN, price, quantity);
        this.subject = subject;
    }

    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getMediaType(){
        return super.getAverageRating()>=4.5 ? "Best Academic Book" : "Academic Book";
    }

    @Override
    public String toString() {
        return getMediaType() + ": " + getTitle() + " [" + subject + "]";
    }

}
