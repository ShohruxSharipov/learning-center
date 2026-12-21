package uz.pdp.student.studentsDAO;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.student.Students;
import uz.pdp.student.studentExceptionHandler.StudentNotFoundExeption;

import java.util.List;

@Repository
public class StudentDAO {
    private final JdbcTemplate jdbcTemplate;

    public StudentDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public RowMapper<Students> studentsRowMapper = (rs, n) -> Students.builder()
            .id(rs.getInt("id"))
            .firstName(rs.getString("firstName"))
            .phone(rs.getString("phone"))
            .age(rs.getInt("age"))
            .active(rs.getBoolean("active"))
            .photo(rs.getString("photo"))
            .build();

    public void save(Students students) {
        String sql = "insert into students(firstName,phone, age, active, photo) values(?,?,?,?,?)";
        jdbcTemplate.update(
                sql,
                students.getFirstName(),
                students.getPhone(),
                students.getAge(),
                students.isActive(),
                students.getPhoto()
        );

    }

    public List<Students> findAll() {
        String sql = "select id, firstName, phone, age, active, photo from students";
        return jdbcTemplate.query(sql, studentsRowMapper);
    }

    public void deleteStudentById(int id) {
        String sql = "delete from students where id = ?";
        int update = jdbcTemplate.update(sql, id);
        if (update == 0) {
            throw new StudentNotFoundExeption("not found by given " + id + " id");
        }
    }

    public Students findStudentById(int id) {
        String sql = "select id, firstName, phone, age, active, photo from students where id = ?";
        Students query;
        try {
            query = jdbcTemplate.queryForObject(sql, studentsRowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            throw new StudentNotFoundExeption("not found by given " + id + " id");
        }
        return query;
    }

}
