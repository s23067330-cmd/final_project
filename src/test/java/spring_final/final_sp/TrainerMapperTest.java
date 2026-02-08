package spring_final.final_sp;

import org.junit.jupiter.api.Test;
import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Entity.Trainer;
import spring_final.final_sp.mapper.TrainerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TrainerMapperTest {

    @Autowired
    private TrainerMapper trainerMapper;

    @Test
    public void testTrainerMapper() {
        Trainer trainer = new Trainer();
        trainer.setId(1L);
        trainer.setFullName("Иванов Иван");
        trainer.setSpecialization("Дрессировка");
        trainer.setLicenseNumber("T001");
        trainer.setExperienceYears(5);

        TrainerDto dto = trainerMapper.toDto(trainer);
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("Иванов Иван", dto.getFullNameDTO());
        assertEquals("Дрессировка", dto.getSpecialization());
        assertEquals("T001", dto.getLicenseNumber());
        assertEquals(5, dto.getExperienceYears());

        TrainerDto dto2 = new TrainerDto();
        dto2.setId(2L);
        dto2.setFullNameDTO("Петров Петр");
        dto2.setSpecialization("Спорт");
        dto2.setLicenseNumber("T002");
        dto2.setExperienceYears(3);

        Trainer trainer2 = trainerMapper.toEntity(dto2);
        assertNotNull(trainer2);
        assertEquals(2L, trainer2.getId());
        assertEquals("Петров Петр", trainer2.getFullName());
        assertEquals("Спорт", trainer2.getSpecialization());
        assertEquals("T002", trainer2.getLicenseNumber());
        assertEquals(3, trainer2.getExperienceYears());
    }
}