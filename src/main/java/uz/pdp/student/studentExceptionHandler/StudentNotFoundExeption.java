package uz.pdp.student.studentExceptionHandler;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Student not found")
public class StudentNotFoundExeption extends RuntimeException {
    public StudentNotFoundExeption(String message) {
        super(message);
    }
}
