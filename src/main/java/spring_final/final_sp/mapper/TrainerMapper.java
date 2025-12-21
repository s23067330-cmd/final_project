package spring_final.final_sp.mapper;

import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Entity.Trainer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TrainerMapper {

    @Mapping(target = "fullNameDto", source = "fullName")
    TrainerDto toDto(Trainer trainer);

    @Mapping(target = "fullName", source = "fullNameDto")
    Trainer toEntity(TrainerDto trainerDto);

    List<TrainerDto> toDtoList(List<Trainer> trainers);
}