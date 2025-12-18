package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Animal;
import spring_final.final_sp.Repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;

    @Override
    public List<Animal> getAll() {
        return animalRepository.findAll();
    }

    @Override
    public Animal getById(Long id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found"));
    }

    @Override
    public Animal add(Animal animal) {
        return animalRepository.save(animal);
    }

    @Override
    public Animal update(Long id, Animal animal) {
        Animal existing = getById(id);
        existing.setName(animal.getName());
        existing.setSpecies(animal.getSpecies());
        existing.setBreed(animal.getBreed());
        return animalRepository.save(existing);
    }

    @Override
    public Boolean delete(Long id) {
        animalRepository.deleteById(id);
        return true;
    }
}