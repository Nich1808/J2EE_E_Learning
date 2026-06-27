package co.istad.nich.elearning.features.course;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface CourseRepository extends JpaRepository<Course, Integer> {

    boolean existsBySlug(String slug);

    @Query("SELECT c FROM Course c")
    List<Course> allCourses();

    @Query("SELECT c FROM Course c WHERE c.id = :id")
    Course byId(@Param("id") Integer id);
}
