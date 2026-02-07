package lomtev.dev;

import lomtev.dev.model.User;
import lomtev.dev.service.PostService;
import lomtev.dev.service.UserService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");
        UserService userService = context.getBean(UserService.class);
        PostService postService = context.getBean(PostService.class);
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        User user1 = userService.createUser("Max");
        User user2 = userService.createUser("Jack");
        User user3 = userService.createUser("John");

        postService.createPost("Animals", user1);
        postService.createPost("Science", user1);
        postService.createPost("Planet", user1);
        postService.createPost("Sports", user2);

        //N+1 problem
        try (Session session = sessionFactory.openSession()) {
            List<User> userList = session.createQuery("""
                    select u from User u
                    """, User.class).list();
        }

        System.out.println("------------------------------------------- ");

        //N+1 problem resolved
        try (Session session = sessionFactory.openSession()) {
            List<User> userList = session.createQuery("""
                    select u from User u left join fetch u.posts 
                    """, User.class).list();
        }


    }
}
