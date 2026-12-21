package uz.pdp.teacher.exception;

import lombok.Getter;

@Getter
public class TeacherNotFoundException extends RuntimeException {

    private final Integer id;

    public TeacherNotFoundException(Integer id) {
        super("Teacher not found : " + id);
        this.id = id;
    }

}
