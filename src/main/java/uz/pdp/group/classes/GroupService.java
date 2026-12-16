package uz.pdp.group.classes;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;
import uz.pdp.group.exception.GroupIsFull;
import uz.pdp.group.exception.GroupNotFoundException;

import java.util.List;

@Service
public class GroupService {
    private final JdbcTemplate jdbcTemplate;

    public GroupService(@Qualifier("getTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }



    private final RowMapper<Group> groupRowMapper = ((rs, rowNum) -> Group.builder()
            .id(rs.getInt("id"))
            .name(rs.getString("name"))
            .courseName(rs.getString("courseName"))
            .capacity(rs.getInt("capacity"))
            .studentCount(rs.getInt("studentCount"))
            .image(rs.getString("image"))
            .build());




    public List<Group> getGroupList() {
        return jdbcTemplate.query("select * from groups order by id", groupRowMapper);
    }

    public Group findGroupById(Integer id) {
        List<Group> result = jdbcTemplate.query(
                "select * from groups where id = ?", groupRowMapper,id);
        if (result.isEmpty()) {
            throw new GroupNotFoundException(" id is not correct Check brother !  %s".formatted(id));
        }
        return result.getFirst();
    }



    public void addGroup(Group group) {
        jdbcTemplate.update(
                "insert into groups (name, courseName, capacity, studentCount, image) " +
                        "values (?, ?, ?, ?, ?)",

                group.getName(), group.getCourseName(),
                group.getCapacity(), group.getStudentCount(),
                group.getImage());
    }



    public void removeGroup(Integer id) {
        findGroupById(id);
        jdbcTemplate.update("delete  from groups where id = ?", id);
    }




    public void addStudentIntoG(Integer id) {
        Group group = findGroupById(id);

        if (group.getCapacity() <= group.getStudentCount()) {
            throw new GroupIsFull("group: %s is not empty, and suitable for you ".formatted(group.getName()));
        }
        jdbcTemplate.update("update groups set studentCount=studentCount+1 where id =? ", id);
    }




}