package spring_final.final_sp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrainerDto {
    private Long id;
    private String fullNameDTO;
    private String specialization;
    private String licenseNumber;
    private Integer experienceYears;
}