package uz.pdp.payment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PaymentDTO {
    @NotBlank(message = "Name cant be empty")
    private String studentName;
    @Positive(message = "Amount can be less then 0")
    private Double amount;
    @Pattern(
            regexp = "(?i)^(cash|card|other)$",
            message = "Payment type must be cash, card, or other"
    )
    private String type;
    @PastOrPresent(message = "Choose past or present. Not future")
    private LocalDate date;
}
