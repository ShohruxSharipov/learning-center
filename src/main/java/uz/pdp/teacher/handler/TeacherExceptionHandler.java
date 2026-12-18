package uz.pdp.teacher.handler;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.teacher.exception.FileTooLargeException;
import uz.pdp.teacher.exception.InvalidFileTypeException;
import uz.pdp.teacher.exception.TeacherNotFoundException;

@ControllerAdvice(basePackages = "uz.pdp.teacher")
public class TeacherExceptionHandler {

    private final MessageSource messageSource;

    public TeacherExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(TeacherNotFoundException.class)
    public ModelAndView handleNotFound(TeacherNotFoundException e, HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView("teacher/not-found");
        modelAndView.setStatus(HttpStatus.NOT_FOUND);
        modelAndView.addObject("id", e.getId());
        modelAndView.addObject("path", request.getRequestURI());
        return modelAndView;
    }

    @ExceptionHandler(InvalidFileTypeException.class)
    public ModelAndView handleInvalidType(InvalidFileTypeException e) {
        ModelAndView modelAndView = new ModelAndView("teacher/file-error");
        modelAndView.setStatus(HttpStatus.BAD_REQUEST);
        modelAndView.addObject("errorKey", "teacher.error.invalidType");
        return modelAndView;
    }

    @ExceptionHandler(FileTooLargeException.class)
    public ModelAndView handlerTooLarge(FileTooLargeException e) {
        ModelAndView modelAndView = new ModelAndView("teacher/file-error");
        modelAndView.setStatus(HttpStatus.BAD_REQUEST);
        modelAndView.addObject("errorKey", "teacher.error.tooLarge");
        return modelAndView;
    }

}
