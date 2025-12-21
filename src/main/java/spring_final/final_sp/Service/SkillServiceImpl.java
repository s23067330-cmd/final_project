package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Entity.Skill;
import spring_final.final_sp.mapper.SkillMapper;
import spring_final.final_sp.Repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;
    private final SkillMapper skillMapper;

    @Override
    public List<SkillDto> getAll() {
        List<Skill> skills = skillRepository.findAll();
        return skillMapper.toDtoList(skills);
    }

    @Override
    public SkillDto getById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + id));
        return skillMapper.toDto(skill);
    }

    @Override
    public SkillDto add(SkillDto skillDto) {
        Skill skill = skillMapper.toEntity(skillDto);
        Skill saved = skillRepository.save(skill);
        return skillMapper.toDto(saved);
    }

    @Override
    public SkillDto update(Long id, SkillDto skillDto) {
        Skill existing = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + id));

        existing.setName(skillDto.getNameDTO());
        existing.setSkillDescription(skillDto.getDescription());
        existing.setCategory(skillDto.getCategory());

        Skill updated = skillRepository.save(existing);
        return skillMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new RuntimeException("Skill not found with id: " + id);
        }
        skillRepository.deleteById(id);
    }
}