package uz.pdp.payment.controller;

import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.payment.dto.PaymentDTO;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.service.PaymentService;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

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
            @Valid @ModelAttribute PaymentDTO dto,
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
    public String getAllPayments(
            @CookieValue("language") String language,
            @RequestParam(name = "lang", required = false) String lang,
            @RequestParam(name = "type", required = false) String type,
            Model model) {
        String setLang = Objects.requireNonNullElse(language, lang);
        Locale.forLanguageTag(setLang);
        List<Payment> all = service.getAll(type);
        model.addAttribute("payments",all);
        model.addAttribute("total",service.getTotalAmount());
        return "payment/list";
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<Resource> viewReceipt(@PathVariable(name = "id") Integer id) {
        Resource receipt = service.getReceipt(id);
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(receipt);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> getReceipt(@PathVariable(name = "id") Integer id) {
        Resource receipt = service.getReceipt(id);
        return ResponseEntity.ok().header("Content-Disposition","attachment; filename = " + receipt.getFilename()).contentType(MediaType.IMAGE_JPEG).body(receipt);
    }

    @GetMapping("/delete/{id}")
    public String deletePayment(@PathVariable(name = "id") Integer id) throws IOException {
        System.out.println("Controller hit");
        service.deletePayment(id);
        return "redirect:/payments";
    }
}
