package lomtev.dev.service;

import lomtev.dev.model.Course;
import lomtev.dev.util.TransactionHelper;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final TransactionHelper transactionHelper;

    public CourseService(TransactionHelper transactionHelper) {
        this.transactionHelper = transactionHelper;
    }

    public Course saveCourse(Course course) {
        return transactionHelper.executeInTransaction(session -> {
            session.persist(course);
            return course;
        });
    }

    public void addStudentToCourse(Long courseId, Long studentId) {
        transactionHelper.executeInTransaction(session -> {

            String sql = """
                INSERT INTO student_courses (student_id, course_id)
                VALUES (:studentId, :courseld);
                """;

            session.createNativeQuery(sql, Void.class)
                    .setParameter("studentId", studentId)
                    .setParameter("courseld", courseId)
                    .executeUpdate();
        });
    }

}
