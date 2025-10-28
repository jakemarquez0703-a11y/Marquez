import java.util.ArrayList;

class Review {
    private String reviewer;
    private String comment;
    private int rating; // Rating out of 10

    public Review(String reviewer, String comment, int rating) {
        this.reviewer = reviewer;
        this.comment = comment;
        this.rating = rating;
    }

    public String getReviewer() { return reviewer; }
    public String getComment() { return comment; }
    public int getRating() { return rating; }

    @Override
    public String toString() {
        return reviewer + " (" + rating + "/10): " + comment;
    }
}

class Movie {
    private String title;
    private String director;
    private ArrayList<String> actors;
    private ArrayList<Review> reviews;

    public Movie(String title, String director) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public void addActor(String actor) {
        actors.add(actor);
    }

    public ArrayList<String> getActors() {
        return actors;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }

    public String getTitle() { return title; }
    public String getDirector() { return director; }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Actors: " + actors);
        System.out.println("Reviews:");
        if (reviews.isEmpty()) {
            System.out.println("  (No reviews yet)");
        } else {
            for (Review r : reviews) {
                System.out.println("  - " + r);
            }
        }
    }
}

public class MovieDemo {
    public static void main(String[] args) {
        Movie movie = new Movie("Inception", "Christopher Nolan");
        movie.addActor("Leonardo DiCaprio");
        movie.addActor("Joseph Gordon-Levitt");
        movie.addActor("Ellen Page");

        movie.addReview(new Review("Alice", "Amazing movie, very creative!", 9));
        movie.addReview(new Review("Bob", "Loved the visuals and story.", 8));

        movie.displayInfo();
    }
}