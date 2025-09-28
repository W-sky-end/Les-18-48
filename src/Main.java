import java.awt.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Inception", "Sci-Fi", 9));
        movies.add(new Movie("Titanic", "Drama", 8));
        movies.add(new Movie("The Room", "Drama", 3));
        movies.add(new Movie("Interstellar", "Sci-Fi", 10));
        movies.add(new Movie("Joker", "Thriller", 7));

        //1.
        System.out.println("Full list of movies:");
        movies.forEach(System.out::println);
        System.out.println("---------------------");
        //2.
        movies.removeIf(movie -> movie.getRating() < 5);
        //3.
        System.out.println("List is ");
        movies.sort((m1, m2) -> m2.getRating() - m1.getRating());
        System.out.println("---------------------");
        //4.
        movies.sort((m1, m2) -> m1.getTitle().compareTo(m2.getTitle()));
        System.out.println("Titel :A -> Z");
        movies.forEach(System.out::println);
        System.out.println("---------------------");
        //5.
        movies.stream().filter(movie -> movie.getGenre().
                equalsIgnoreCase("Sci-Fi")).forEach(System.out::println);
    }
}
