package spring_boot.session12_it210_bai5.model.entiity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experience;
    private String phone;
    private String address;
    private String joinDate;
}