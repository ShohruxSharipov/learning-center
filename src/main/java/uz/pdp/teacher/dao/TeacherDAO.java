package uz.pdp.teacher.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.teacher.model.Teacher;

import java.util.List;

@Repository
public class TeacherDAO {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Teacher> rowMapper = new BeanPropertyRowMapper<>(Teacher.class);

    public TeacherDAO(JdbcTemplate template) {
        this.jdbcTemplate = template;
    }

    public List<Teacher> findAll() {
        String sql = "select * from teachers order by id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Teacher findById(Integer id) {
        String sql = "select * from teachers where id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    public void save(Teacher teacher) {
        String sql = "insert into teachers(fullName, subject, experience, photo, cv)" +
                "values (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                teacher.getFullName(),
                teacher.getSubject(),
                teacher.getExperience(),
                teacher.getPhoto(),
                teacher.getCv());
    }

    public void delete(Integer id) {
        String sql = "delete from teachers where id = ?;";
        jdbcTemplate.update(sql, id);
    }

}
