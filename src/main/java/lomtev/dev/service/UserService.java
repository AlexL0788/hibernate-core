package lomtev.dev.service;

import lomtev.dev.model.User;
import lomtev.dev.util.TransactionHelper;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final TransactionHelper transactionHelper;
    private final SessionFactory sessionFactory;

    public UserService(TransactionHelper transactionHelper, SessionFactory sessionFactory) {
        this.transactionHelper = transactionHelper;
        this.sessionFactory = sessionFactory;
    }

    public User createUser(String name) {
        return transactionHelper.executeInTransaction(session -> {
            User user = new User(name);
            session.persist(user);
            return user;
        });
    }

    public User getUser(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    select u from User u where u.id = :id
                    """, User.class).setParameter("id", id).getSingleResult();
        }
    }
}
