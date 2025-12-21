package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.TrainerDto;
import java.util.List;

public interface TrainerService {
    List<TrainerDto> getAll();
    TrainerDto getById(Long id);
    TrainerDto add(TrainerDto trainerDto);
    TrainerDto update(Long id, TrainerDto trainerDto);
    void delete(Long id);
}