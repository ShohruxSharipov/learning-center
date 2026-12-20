package uz.pdp.payment.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class PaymentExceptionHandler {

    @ExceptionHandler(PaymentNotFound.class)
    public ModelAndView paymentNotFound(HttpServletRequest req, PaymentNotFound e) {
        ModelAndView view = new ModelAndView("payment/PaymentNotFound");
        view.addObject("message",e.getMessage());
        view.addObject("path",req.getRequestURL());
        return view;
    }
}
