package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Animal;
import java.util.List;

public interface AnimalService {
    List<Animal> getAll();

    Animal getById(Long id);

    void add(Animal animal);

    void update(Long id, Animal animal);

    void delete(Long id);
}