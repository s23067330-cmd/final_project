package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Trainer;
import spring_final.final_sp.Repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;

    @Override
    public List<Trainer> getAll() {
        return trainerRepository.findAll();
    }

    @Override
    public Trainer getById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));
    }

    @Override
    public void add(Trainer trainer) {
        trainerRepository.save(trainer);
    }

    @Override
    public void update(Long id, Trainer trainer) {
        Trainer existing = getById(id);
        existing.setFullName(trainer.getFullName());
        existing.setSpecialization(trainer.getSpecialization());
        existing.setLicenseNumber(trainer.getLicenseNumber());
        existing.setExperienceYears(trainer.getExperienceYears());
        trainerRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        trainerRepository.deleteById(id);
    }
}