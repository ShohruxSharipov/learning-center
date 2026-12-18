package uz.pdp.course;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Course {
    private Integer id;
    private String name;
    private String level;
    private Double price;
    private Integer durationMonths;
    private String image;
}
