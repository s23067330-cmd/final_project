package spring_final.final_sp.mapper;

import org.springframework.stereotype.Component;
import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Entity.Skill;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SkillMapperImpl implements SkillMapper {

    @Override
    public SkillDto toDto(Skill skill) {
        if (skill == null) return null;

        SkillDto dto = new SkillDto();
        dto.setId(skill.getId());
        dto.setNameDTO(skill.getName());
        dto.setDescription(skill.getSkillDescription());
        dto.setCategory(skill.getCategory());
        return dto;
    }

    @Override
    public Skill toEntity(SkillDto skillDto) {
        if (skillDto == null) return null;

        Skill skill = new Skill();
        skill.setId(skillDto.getId());
        skill.setName(skillDto.getNameDTO());
        skill.setSkillDescription(skillDto.getDescription());
        skill.setCategory(skillDto.getCategory());
        return skill;
    }

    @Override
    public List<SkillDto> toDtoList(List<Skill> skills) {
        if (skills == null) return null;

        return skills.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}