package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Trainer;
import java.util.List;

public interface TrainerService {
    List<Trainer> getAll();
    Trainer getById(Long id);
    void add(Trainer trainer);
    void update(Long id, Trainer trainer);
    void delete(Long id);
}