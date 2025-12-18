package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Trainer;
import java.util.List;

public interface TrainerService {
    List<Trainer> getAll();
    Trainer getById(Long id);
    Trainer add(Trainer trainer);
    Trainer update(Long id, Trainer trainer);
    Boolean delete(Long id);
}