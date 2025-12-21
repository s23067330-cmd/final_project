package spring_final.final_sp.mapper;

import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Entity.Animal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AnimalMapper {

    @Mapping(target = "nameDto", source = "name")
    AnimalDto toDto(Animal animal);

    @Mapping(target = "name", source = "nameDto")
    Animal toEntity(AnimalDto animalDto);

    List<AnimalDto> toDtoList(List<Animal> animals);
}