package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.AnimalDto;
import java.util.List;

public interface AnimalService {
    List<AnimalDto> getAll();
    AnimalDto getById(Long id);
    AnimalDto add(AnimalDto animalDto);
    AnimalDto update(Long id, AnimalDto animalDto);
    void delete(Long id);
}