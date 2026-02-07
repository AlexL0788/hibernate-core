package lomtev.dev;

import lomtev.dev.model.Course;
import lomtev.dev.model.Student;
import lomtev.dev.service.CourseService;
import lomtev.dev.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");

        CourseService courseService = context.getBean(CourseService.class);
        StudentService studentService = context.getBean(StudentService.class);

        Student student1 = new Student("Max");
        Student student2 = new Student("Bob");

        studentService.saveStudent(student1);
        studentService.saveStudent(student2);

        Course course1 = new Course("Math");
        Course course2 = new Course("Computer Science");
        Course course3 = new Course("Biology");

        courseService.saveCourse(course1);
        courseService.saveCourse(course2);
        courseService.saveCourse(course3);


        courseService.addStudentToCourse(1L, 1L);
        courseService.addStudentToCourse(2L, 1L);
        courseService.addStudentToCourse(3L, 1L);

        Student studentFromDB = studentService.getById(1L);
        System.out.println();
    }
}
