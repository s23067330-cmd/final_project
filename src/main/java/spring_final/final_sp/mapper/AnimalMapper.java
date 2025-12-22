package spring_final.final_sp.mapper;

import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Entity.Animal;
import java.util.List;

public interface AnimalMapper {
    AnimalDto toDto(Animal animal);
    Animal toEntity(AnimalDto animalDto);
    List<AnimalDto> toDtoList(List<Animal> animals);
}