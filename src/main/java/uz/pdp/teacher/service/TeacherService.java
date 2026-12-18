package uz.pdp.teacher.service;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import uz.pdp.teacher.dao.TeacherDAO;
import uz.pdp.teacher.exception.TeacherNotFoundException;
import uz.pdp.teacher.model.Teacher;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherDAO teacherDAO;

    public TeacherService(TeacherDAO teacherDAO) {
        this.teacherDAO = teacherDAO;
    }

    public List<Teacher> findAll() {
        return teacherDAO.findAll();
    }

    public Teacher findById(Integer id) {
        try {
            return teacherDAO.findById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new TeacherNotFoundException(id);
        }
    }

    public void save(Teacher teacher) {
        teacherDAO.save(teacher);
    }

    public void delete(Integer id) {
        teacherDAO.delete(id);
    }

}
