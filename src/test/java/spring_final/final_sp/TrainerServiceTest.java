package spring_final.final_sp;

import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Service.TrainerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
public class TrainerServiceTest {

    @Autowired
    private TrainerService trainerService;

    private TrainerDto createOne() {
        TrainerDto dto = new TrainerDto();
        dto.setFullNameDTO("Иванов Иван");
        dto.setSpecialization("Дрессировка");
        dto.setLicenseNumber("T001");
        dto.setExperienceYears(5);
        return trainerService.add(dto);
    }

    @Test
    void getAllTest() {
        createOne();
        List<TrainerDto> dtos = trainerService.getAll();
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());
        for (int i = 0; i < dtos.size(); i++) {
            TrainerDto dto = dtos.get(i);
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getFullNameDTO());
        }
    }

    @Test
    void getByIdTest() {
        TrainerDto created = createOne();
        Long someId = created.getId();
        TrainerDto dto = trainerService.getById(someId);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getFullNameDTO());

        Assertions.assertThrows(RuntimeException.class, () -> {
            trainerService.getById(-1L);
        });
    }

    @Test
    void addTest() {
        TrainerDto dto = new TrainerDto();
        dto.setFullNameDTO("Петров Петр");
        dto.setSpecialization("Спорт");
        dto.setLicenseNumber("T002");
        dto.setExperienceYears(3);

        TrainerDto created = trainerService.add(dto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertNotNull(created.getFullNameDTO());

        Assertions.assertEquals(dto.getFullNameDTO(), created.getFullNameDTO());

        TrainerDto getDto = trainerService.getById(created.getId());
        Assertions.assertNotNull(getDto);
        Assertions.assertNotNull(getDto.getId());
        Assertions.assertNotNull(getDto.getFullNameDTO());

        Assertions.assertEquals(created.getFullNameDTO(), getDto.getFullNameDTO());
    }

    @Test
    void updateTest() {
        TrainerDto created = createOne();
        Long someId = created.getId();

        TrainerDto updateDto = new TrainerDto();
        updateDto.setFullNameDTO("Новый тренер");
        updateDto.setSpecialization("Новая специализация");
        updateDto.setLicenseNumber("T999");
        updateDto.setExperienceYears(10);

        TrainerDto updated = trainerService.update(someId, updateDto);
        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getFullNameDTO());

        Assertions.assertEquals("Новый тренер", updated.getFullNameDTO());

        TrainerDto after = trainerService.getById(someId);
        Assertions.assertNotNull(after);
        Assertions.assertNotNull(after.getId());
        Assertions.assertNotNull(after.getFullNameDTO());

        Assertions.assertEquals("Новый тренер", after.getFullNameDTO());
    }

    @Test
    void deleteTest() {
        TrainerDto created = createOne();
        Long someId = created.getId();

        Assertions.assertNotNull(trainerService.getById(someId));

        trainerService.delete(someId);

        Assertions.assertThrows(RuntimeException.class, () -> {
            trainerService.getById(someId);
        });
    }
}