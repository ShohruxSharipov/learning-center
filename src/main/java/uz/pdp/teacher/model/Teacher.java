package uz.pdp.teacher.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Teacher {
    private Integer id;
    private String fullName;
    private String subject;
    private Integer experience;
    private String photo;
    private String cv;
}
