package lomtev.dev;

import lomtev.dev.model.User;
import lomtev.dev.model.UserProfile;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        UserProfile userProfile = new UserProfile();
        userProfile.setBio("Some bio");

        User user = new User("Max", 25, userProfile);

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        }

        try (Session session = sessionFactory.openSession()) {
            User user1 = session.find(User.class, 1L);
            System.out.println();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }
}
