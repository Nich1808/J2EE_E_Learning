package co.istad.nich.elearning;


import co.istad.nich.elearning.features.course.CourseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
@Slf4j
public class ElearningA01M1Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ElearningA01M1Application.class, args);
    }

    private CourseRepository courseRepository;

    @Autowired
    public void setCourseRepository(CourseRepository courseRepository)
    {
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
//
//        List<Course> courses = courseRepository.allCourses();
//
//        Course course = courseRepository.byId(1);
//
//        System.out.println("find course by id: " + course.getTitle());
//
//        for(Course c : courses)
//        {
//            System.out.println(c.getTitle());
//        }
    }
}