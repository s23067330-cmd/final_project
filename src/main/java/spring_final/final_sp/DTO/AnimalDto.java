package spring_final.final_sp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnimalDto {
    private Long id;
    private String nameDto;
    private String species;
    private String breed;
    private String birthDate;

}