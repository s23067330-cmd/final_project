package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Entity.Animal;
import spring_final.final_sp.mapper.AnimalMapper;
import spring_final.final_sp.Repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;
    private final AnimalMapper animalMapper;

    @Override
    public List<AnimalDto> getAll() {
        List<Animal> animals = animalRepository.findAll();
        return animalMapper.toDtoList(animals);
    }

    @Override
    public AnimalDto getById(Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found"));
        return animalMapper.toDto(animal);
    }

    @Override
    public AnimalDto add(AnimalDto animalDto) {
        Animal animal = animalMapper.toEntity(animalDto);
        Animal saved = animalRepository.save(animal);
        return animalMapper.toDto(saved);
    }

    @Override
    public AnimalDto update(Long id, AnimalDto animalDto) {
        Animal existing = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found"));

        existing.setName(animalDto.getNameDto());
        existing.setSpecies(animalDto.getSpecies());
        existing.setBreed(animalDto.getBreed());
        existing.setBirthDate(animalDto.getBirthDate());

        Animal updated = animalRepository.save(existing);
        return animalMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        animalRepository.deleteById(id);
    }
}