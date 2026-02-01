package lomtev.dev.repository;

import lomtev.dev.model.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieRepository {
    private final SessionFactory sessionFactory;

    public MovieRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void addMovie(Movie movie) {
        try (Session session = this.sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(movie);
            session.getTransaction().commit();
        }
    }

    public List<Movie> getAllMovies() {
        try (Session session = this.sessionFactory.openSession()) {
            return session.createQuery("SELECT m from Movie m", Movie.class).list();
        }
    }

    public List<Movie> findByGenre(String genre) {
        try (Session session = this.sessionFactory.openSession()) {
            return session.createQuery("SELECT m from Movie m where m.genre = :genre", Movie.class)
                    .setParameter("genre", genre)
                    .list();
        }
    }

    public void deleteMovie(Long id) {
        try (Session session = this.sessionFactory.openSession()) {
            session.beginTransaction();
            session.createQuery("DELETE from Movie m where m.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();
            session.getTransaction().commit();
        }
    }
}
