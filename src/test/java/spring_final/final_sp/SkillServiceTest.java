package spring_final.final_sp;

import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Service.SkillService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
public class SkillServiceTest {

    @Autowired
    private SkillService skillService;

    private SkillDto createOne() {
        SkillDto dto = new SkillDto();
        dto.setNameDTO("Бег");
        dto.setDescription("передвижение");
        dto.setCategory("Физические");
        return skillService.add(dto);
    }

    @Test
    void getAllTest() {
        createOne();
        List<SkillDto> dtos = skillService.getAll();
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());
        for (int i = 0; i < dtos.size(); i++) {
            SkillDto dto = dtos.get(i);
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDTO());
        }
    }

    @Test
    void getByIdTest() {
        SkillDto created = createOne();
        Long someId = created.getId();
        SkillDto dto = skillService.getById(someId);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDTO());

        Assertions.assertThrows(RuntimeException.class, () -> {
            skillService.getById(-1L);
        });
    }

    @Test
    void addTest() {
        SkillDto dto = new SkillDto();
        dto.setNameDTO("Плавание");
        dto.setDescription("Передвижение в воде");
        dto.setCategory("Физические");

        SkillDto created = skillService.add(dto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertNotNull(created.getNameDTO());

        Assertions.assertEquals(dto.getNameDTO(), created.getNameDTO());

        SkillDto getDto = skillService.getById(created.getId());
        Assertions.assertNotNull(getDto);
        Assertions.assertNotNull(getDto.getId());
        Assertions.assertNotNull(getDto.getNameDTO());

        Assertions.assertEquals(created.getNameDTO(), getDto.getNameDTO());
    }

    @Test
    void updateTest() {
        SkillDto created = createOne();
        Long someId = created.getId();

        SkillDto updateDto = new SkillDto();
        updateDto.setNameDTO("Быстрый бег");
        updateDto.setDescription("Очень быстрое передвижение");
        updateDto.setCategory("Спортивные");

        SkillDto updated = skillService.update(someId, updateDto);
        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDTO());

        Assertions.assertEquals("Быстрый бег", updated.getNameDTO());

        SkillDto after = skillService.getById(someId);
        Assertions.assertNotNull(after);
        Assertions.assertNotNull(after.getId());
        Assertions.assertNotNull(after.getNameDTO());

        Assertions.assertEquals("Быстрый бег", after.getNameDTO());
    }

    @Test
    void deleteTest() {
        SkillDto created = createOne();
        Long someId = created.getId();

        Assertions.assertNotNull(skillService.getById(someId));

        skillService.delete(someId);

        Assertions.assertThrows(RuntimeException.class, () -> {
            skillService.getById(someId);
        });
    }
}