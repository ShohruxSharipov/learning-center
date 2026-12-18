package uz.pdp.payment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.payment.dto.PaymentDTO;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.service.PaymentService;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public String savePaymentPage() {
        return "payment/add";
    }

    @PostMapping("/add")
    public String savePayment(
            @ModelAttribute PaymentDTO dto,
            @RequestParam(name = "receipt") MultipartFile receipt) throws IOException {
        service.save(dto,receipt);
        return "redirect:/payments";
    }

    @GetMapping("/{id}")
    public String getPayment(@PathVariable(name = "id") Integer id, Model model) {
        Payment payment = service.getById(id);
        model.addAttribute("payment",payment);
        return "payment/view";
    }

    @GetMapping()
    public String getAllPayments(@RequestParam(name = "type", required = false) String type, Model model) {

        List<Payment> all = service.getAll(type);
        model.addAttribute("payments",all);
        return "payment/list";
    }
}
