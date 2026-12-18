package uz.pdp.payment.entity;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Payment {
    private Integer id;
    private String studentName;
    private Double amount;
    private String type;
    private Date date;
    private String receipt;
}
