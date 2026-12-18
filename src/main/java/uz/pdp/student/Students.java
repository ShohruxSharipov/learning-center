package uz.pdp.student;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Students {
    private Integer id;
    private String firstName;
    private String phone;
    private int age;
    private boolean active;
    private String photo;
}
