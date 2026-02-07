package lomtev.dev.service;

import lomtev.dev.model.Post;
import lomtev.dev.model.User;
import lomtev.dev.util.TransactionHelper;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    private final TransactionHelper transactionHelper;

    public PostService(TransactionHelper transactionHelper) {
        this.transactionHelper = transactionHelper;
    }

    public Post createPost(String title, User user) {
        return transactionHelper.executeInTransaction(session -> {
            Post post = new Post(title, user);
            session.persist(post);
            return post;
        });
    }
}
