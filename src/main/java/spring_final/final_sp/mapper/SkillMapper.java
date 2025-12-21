package spring_final.final_sp.mapper;

import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Entity.Skill;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SkillMapper {

    @Mapping(target = "nameDTO", source = "name")
    SkillDto toDto(Skill skill);

    @Mapping(target = "name", source = "nameDTO")
    Skill toEntity(SkillDto skillDto);

    List<SkillDto> toDtoList(List<Skill> skills);
}