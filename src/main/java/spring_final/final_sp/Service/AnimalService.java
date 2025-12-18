package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Animal;
import java.util.List;

public interface AnimalService {
    List<Animal> getAll();

    Animal getById(Long id);

    Animal add(Animal animal);

    Animal update(Long id, Animal animal);

    Boolean delete(Long id);
}