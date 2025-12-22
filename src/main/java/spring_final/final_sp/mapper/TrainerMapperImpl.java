package spring_final.final_sp.mapper;

import org.springframework.stereotype.Component;
import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Entity.Trainer;

import java.util.List;
import java.util.stream.Collectors;

@Component  // ← ОБЯЗАТЕЛЬНО!
public class TrainerMapperImpl implements TrainerMapper {

    @Override
    public TrainerDto toDto(Trainer trainer) {
        if (trainer == null) return null;

        TrainerDto dto = new TrainerDto();
        dto.setId(trainer.getId());
        dto.setFullNameDTO(trainer.getFullName());
        dto.setSpecialization(trainer.getSpecialization());
        dto.setLicenseNumber(trainer.getLicenseNumber());
        dto.setExperienceYears(trainer.getExperienceYears());
        return dto;
    }

    @Override
    public Trainer toEntity(TrainerDto trainerDto) {
        if (trainerDto == null) return null;

        Trainer trainer = new Trainer();
        trainer.setId(trainerDto.getId());
        trainer.setFullName(trainerDto.getFullNameDTO());
        trainer.setSpecialization(trainerDto.getSpecialization());
        trainer.setLicenseNumber(trainerDto.getLicenseNumber());
        trainer.setExperienceYears(trainerDto.getExperienceYears());
        return trainer;
    }

    @Override
    public List<TrainerDto> toDtoList(List<Trainer> trainers) {
        if (trainers == null) return null;

        return trainers.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}