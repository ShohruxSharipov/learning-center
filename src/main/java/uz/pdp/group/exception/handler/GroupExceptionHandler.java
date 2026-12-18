package uz.pdp.group.exception.handler;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.group.exception.GroupIsFull;
import uz.pdp.group.exception.GroupNotFoundException;

@ControllerAdvice(basePackages = "uz.pdp.group")
public class GroupExceptionHandler {

    @ExceptionHandler(GroupNotFoundException.class)
    public ModelAndView groupNotFound(HttpServletRequest req, Exception ex) {
        ModelAndView mav = new ModelAndView();
        mav.addObject("message", ex.getMessage());
        mav.addObject("path", req.getRequestURI());
        mav.setViewName("group/notFound");
        return mav;
    }


    @ExceptionHandler(GroupIsFull.class)
    public ModelAndView groupIsFull(HttpServletRequest req, Exception ex) {
        ModelAndView mav = new ModelAndView();
        mav.addObject("message", ex.getMessage());
        mav.setViewName("group/full");
        return mav;
    }


}