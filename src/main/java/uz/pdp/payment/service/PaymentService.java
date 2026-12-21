package uz.pdp.payment.service;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.payment.dto.PaymentDTO;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.exceptions.InvalidPaymentException;
import uz.pdp.payment.repository.PaymentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Date;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository repository;
    private final Path path = Paths.get("C:/Users/user/Desktop/learning-center/src/main/java/uz/pdp/images/");

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public void save(PaymentDTO paymentDTO, MultipartFile receipt) throws IOException {
        if (paymentDTO.getAmount() < 0) throw new InvalidPaymentException("Amount can't be negative");
        String extension = StringUtils.getFilenameExtension(receipt.getOriginalFilename());
        String genName = UUID.randomUUID() +"." +extension;
        Files.copy(receipt.getInputStream(), path.resolve(genName), StandardCopyOption.REPLACE_EXISTING);
        var payment = Payment.builder()
                .studentName(paymentDTO.getStudentName())
                .amount(paymentDTO.getAmount())
                .type(paymentDTO.getType())
                .date(Date.valueOf(paymentDTO.getDate()))
                .receipt(genName)
                .build();

        repository.save(payment);
    }

    public Payment getById(Integer id) {
        return repository.getById(id);
    }

    public List<Payment> getAll(String type) {
        if (type != null) {
            return repository.getByType(type);
        }
        return repository.getAll();
    }

    public Resource getReceipt(Integer id) {
        Payment payment = repository.getById(id);
        String receipt = payment.getReceipt();
        FileSystemResource resource = new FileSystemResource(receipt);
        return resource;
    }

    public Double getTotalAmount() {
        return repository.getTotalAmount();
    }

    public void deletePayment(Integer id) throws IOException {
        System.out.println("Service hit");
        Payment payment = repository.getById(id);
        try {
            Files.delete(path.resolve(payment.getReceipt()));
        } catch (IOException e) {
            System.out.println("Couldn't find file");
        }
        repository.delete(id);
    }
}
