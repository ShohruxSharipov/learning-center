package uz.pdp.group.classes;


import jakarta.validation.constraints.*;
import lombok.*;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Group {
   private Integer id;
   private String image;
  @NotBlank(message = " Group must have name ")
   private String name;

   @NotBlank(message = "Group must have  their course")
   private String courseName;

    @Min(value = 10, message = "student must be at least 10")
    @Max(value = 30, message = "student cannot be mor than 30")
    @NotNull (message = "student cannot be null")
   private Integer studentCount;

    @NotNull (message = "capacity cannot be null")
   @Min(value = 10, message = "capacity must be at least 1")
   @Max(value = 30, message = "Capacity cannot be mor than 30")
   private Integer capacity;
}

