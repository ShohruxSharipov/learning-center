package uz.pdp.course;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final JdbcTemplate jdbcTemplate;

    public CourseService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Course> findAll(String search, Double maxPrice) {
        List<Course> courses = jdbcTemplate.query(
                "SELECT * FROM courses ORDER BY id",
                new BeanPropertyRowMapper<>(Course.class));

        List<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (search != null && !course.getName().toLowerCase().contains(search.toLowerCase())) {
                continue;
            }
            if (maxPrice != null && course.getPrice() > maxPrice) {
                continue;
            }
            result.add(course);
        }
        return result;
    }

    public Course findById(Integer id) {
        List<Course> courses = jdbcTemplate.query(
                "SELECT * FROM courses WHERE id = ?",
                new BeanPropertyRowMapper<>(Course.class),
                id);

        if (courses.isEmpty()) {
            throw new CourseNotFoundException("Course not found by id '" + id + "'");
        }
        return courses.get(0);
    }

    public void save(Course course) {
        jdbcTemplate.update(
                "INSERT INTO courses (name, level, price, duration_months, image) VALUES (?, ?, ?, ?, ?)",
                course.getName(), course.getLevel(), course.getPrice(), course.getDurationMonths(), course.getImage());
    }

    public void delete(Integer id) {
        jdbcTemplate.update("DELETE FROM courses WHERE id = ?", id);
    }
}
