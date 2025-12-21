package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.SkillDto;
import java.util.List;

public interface SkillService {
    List<SkillDto> getAll();
    SkillDto getById(Long id);
    SkillDto add(SkillDto skillDto);
    SkillDto update(Long id, SkillDto skillDto);
    void delete(Long id);
}