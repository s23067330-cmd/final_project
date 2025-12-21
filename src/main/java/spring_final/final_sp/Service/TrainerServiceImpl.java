package spring_final.final_sp.Service;

import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Entity.Trainer;
import spring_final.final_sp.mapper.TrainerMapper;
import spring_final.final_sp.Repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;
    private final TrainerMapper trainerMapper;

    @Override
    public List<TrainerDto> getAll() {
        List<Trainer> trainers = trainerRepository.findAll();
        return trainerMapper.toDtoList(trainers);
    }

    @Override
    public TrainerDto getById(Long id) {
        Trainer trainer = trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));
        return trainerMapper.toDto(trainer);
    }

    @Override
    public TrainerDto add(TrainerDto trainerDto) {
        Trainer trainer = trainerMapper.toEntity(trainerDto);
        Trainer saved = trainerRepository.save(trainer);
        return trainerMapper.toDto(saved);
    }

    @Override
    public TrainerDto update(Long id, TrainerDto trainerDto) {
        Trainer existing = trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));

        existing.setFullName(trainerDto.getFullNameDTO());
        existing.setSpecialization(trainerDto.getSpecialization());
        existing.setLicenseNumber(trainerDto.getLicenseNumber());
        existing.setExperienceYears(trainerDto.getExperienceYears());

        Trainer updated = trainerRepository.save(existing);
        return trainerMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        trainerRepository.deleteById(id);
    }
}