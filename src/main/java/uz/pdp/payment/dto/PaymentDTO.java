package uz.pdp.payment.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PaymentDTO {
    private String studentName;
    private Double amount;
    private String type;
    private LocalDate date;
}
