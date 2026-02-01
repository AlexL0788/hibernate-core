package lomtev.dev;

import lomtev.dev.model.Movie;
import lomtev.dev.repository.MovieRepository;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");
        MovieRepository movieRepository = context.getBean(MovieRepository.class);

        Movie movie1 = new Movie("Маска", "Комедия", "1994");
        Movie movie2 = new Movie("Индиана Джонс", "Приключения", "1981");
        Movie movie3 = new Movie("Мистер Бин", "Комедия", "1990");

        movieRepository.addMovie(movie1);
        movieRepository.addMovie(movie2);
        movieRepository.addMovie(movie3);

        List<Movie> allMovies = movieRepository.getAllMovies();

        List<Movie> comedyMovies = movieRepository.findByGenre("Комедия");

        movieRepository.deleteMovie(3L);
    }
}
