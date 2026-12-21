package uz.pdp.student;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Students {
    private Integer id;
    @NotBlank(message = "{student.nameCheck}")
    private String firstName;
    @NotBlank(message = "{student.phoneCheck}")
    private String phone;
    @Min(value = 1, message = "{student.ageMin}") @Max(value = 100, message = "{student.ageMax}")
    private int age;
    private boolean active;
    private String photo;
}
