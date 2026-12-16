package uz.pdp.group.classes;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Group {
   private Integer id;
   private String image;
   private String name;
   private String courseName;
   private Integer studentCount;
   private Integer capacity;
}

