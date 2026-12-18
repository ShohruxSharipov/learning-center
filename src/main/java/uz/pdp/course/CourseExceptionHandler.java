package uz.pdp.course;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice(basePackages = "uz.pdp.course")
public class CourseExceptionHandler {

    @ExceptionHandler(CourseNotFoundException.class)
    public ModelAndView notFound(CourseNotFoundException e, HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView("course/not-found");
        modelAndView.addObject("message", e.getMessage());
        modelAndView.addObject("path", request.getRequestURI());
        return modelAndView;
    }
}
