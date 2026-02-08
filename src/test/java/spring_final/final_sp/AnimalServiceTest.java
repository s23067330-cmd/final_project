package spring_final.final_sp;

import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Service.AnimalService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
public class AnimalServiceTest {

    @Autowired
    private AnimalService animalService;

    private AnimalDto createOne() {
        AnimalDto dto = new AnimalDto();
        dto.setNameDto("Рекс");
        dto.setSpecies("Собака");
        dto.setBreed("Дворняга");
        dto.setBirthDate("2020-01-15");
        return animalService.add(dto);
    }

    @Test
    void getAllTest() {
        createOne();
        List<AnimalDto> dtos = animalService.getAll();
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());
        for (int i = 0; i < dtos.size(); i++) {
            AnimalDto dto = dtos.get(i);
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDto());
        }
    }

    @Test
    void getByIdTest() {
        AnimalDto created = createOne();
        Long someId = created.getId();
        AnimalDto dto = animalService.getById(someId);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDto());

        Assertions.assertThrows(RuntimeException.class, () -> {
            animalService.getById(-1L);
        });
    }

    @Test
    void addTest() {
        AnimalDto dto = new AnimalDto();
        dto.setNameDto("Мурка");
        dto.setSpecies("Кошка");
        dto.setBreed("Сиамская");
        dto.setBirthDate("2021-03-20");

        AnimalDto created = animalService.add(dto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertNotNull(created.getNameDto());

        Assertions.assertEquals(dto.getNameDto(), created.getNameDto());

        AnimalDto getDto = animalService.getById(created.getId());
        Assertions.assertNotNull(getDto);
        Assertions.assertNotNull(getDto.getId());
        Assertions.assertNotNull(getDto.getNameDto());

        Assertions.assertEquals(created.getNameDto(), getDto.getNameDto());
    }

    @Test
    void updateTest() {
        AnimalDto created = createOne();
        Long someId = created.getId();

        AnimalDto updateDto = new AnimalDto();
        updateDto.setNameDto("Новое имя");
        updateDto.setSpecies("Новый вид");
        updateDto.setBreed("Новая порода");
        updateDto.setBirthDate("2022-01-01");

        AnimalDto updated = animalService.update(someId, updateDto);
        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getId());
        Assertions.assertNotNull(updated.getNameDto());

        Assertions.assertEquals("Новое имя", updated.getNameDto());

        AnimalDto after = animalService.getById(someId);
        Assertions.assertNotNull(after);
        Assertions.assertNotNull(after.getId());
        Assertions.assertNotNull(after.getNameDto());

        Assertions.assertEquals("Новое имя", after.getNameDto());
    }

    @Test
    void deleteTest() {
        AnimalDto created = createOne();
        Long someId = created.getId();

        Assertions.assertNotNull(animalService.getById(someId));

        animalService.delete(someId);

        Assertions.assertThrows(RuntimeException.class, () -> {
            animalService.getById(someId);
        });
    }
}