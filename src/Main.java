public class Main {
    public static void main(String[] args) {

        Store store = new Store();

        User u1 = new User("Leen", "leen@gmail.com");
        User u2 = new User("Nada", "omar@egmail.com");

        store.addUser(u1);
        store.addUser(u2);

        Book b1 = new Book("Data Structures", "Adam Smith", "111", 45.0, 5);
        Novel n1 = new Novel("The Silent Sea", "Nora Grey", "222", 35.0, 3, "Mystery");
        AcademicBook a1 = new AcademicBook("Advanced Physics", "Dr. Ali", "333", 60.0, 4, "Physics");

        Movie m1 = new Movie("Inception", "Christopher Nolan", "444", 20.0, 148);
        Movie m2 = new Movie("Interstellar", "Christopher Nolan", "555", 22.0, 169);

        Music mu1 = new Music("Hello", "Adele", "666", 12.0);
        Music mu2 = new Music("Love in the dark", "Adele", "777", 9.0);


        store.addMedia(b1);
        store.addMedia(n1);
        store.addMedia(a1);
        store.addMedia(m1);
        store.addMedia(m2);
        store.addMedia(mu1);
        store.addMedia(mu2);

        System.out.println("\n--- Store Inventory ---");
        for (Media m : store.displayMedia()) {
            System.out.println(m);
        }

        u1.addToCart(b1);
        u1.addToCart(n1);
        u1.addToCart(mu1);

        u1.checkOut();

        b1.addReview(new Review("Leen", 5, "helpful"));
        n1.addReview(new Review("Leen", 4, "Interesting "));
        b1.addReview(new Review("Nada", 4, "difficult "));

        System.out.println("\n--- Book Ratings --- ");
        System.out.println(b1);
        System.out.println(n1);


        System.out.println("\n--- Similar Movie Recommendations --- ");
        m1.recommendSimilarMovies(java.util.List.of(m1, m2));

        System.out.println("\n--- Playlist Generation ---");
        mu1.generatePlaylist(java.util.List.of(mu1, mu2));

        System.out.println("\n--- Leen Purchased Items ---");
        for (Media m : u1.getPurchasedMedia()) {
            System.out.println(m);
        }
    }
}
