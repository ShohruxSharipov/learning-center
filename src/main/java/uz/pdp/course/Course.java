package uz.pdp.course;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Course {
    private Integer id;

    @Size(min = 3, message = "{Size.course.name}")
    @NotBlank(message = "{NotBlank.course.name}")
    private String name;
    private String level;

    @NotNull(message = "{NotNull.course.price}")
    @Positive(message = "{Positive.course.price}")
    private Double price;

    @NotNull
    @Positive(message = "{Positive.course.price}")
    private Integer durationMonths;
    private String image;
}
