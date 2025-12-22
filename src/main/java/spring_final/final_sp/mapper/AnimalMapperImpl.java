package spring_final.final_sp.mapper;

import org.springframework.stereotype.Component;
import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Entity.Animal;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AnimalMapperImpl implements AnimalMapper {

    @Override
    public AnimalDto toDto(Animal animal) {
        if (animal == null) return null;

        AnimalDto dto = new AnimalDto();
        dto.setId(animal.getId());
        dto.setNameDto(animal.getName());
        dto.setSpecies(animal.getSpecies());
        dto.setBreed(animal.getBreed());
        dto.setBirthDate(animal.getBirthDate());
        return dto;
    }

    @Override
    public Animal toEntity(AnimalDto animalDto) {
        if (animalDto == null) return null;

        Animal animal = new Animal();
        animal.setId(animalDto.getId());
        animal.setName(animalDto.getNameDto());
        animal.setSpecies(animalDto.getSpecies());
        animal.setBreed(animalDto.getBreed());
        animal.setBirthDate(animalDto.getBirthDate());
        return animal;
    }

    @Override
    public List<AnimalDto> toDtoList(List<Animal> animals) {
        if (animals == null) return null;

        return animals.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}