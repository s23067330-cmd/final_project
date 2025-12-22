package spring_final.final_sp;

import org.junit.jupiter.api.Test;
import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.Entity.Animal;
import spring_final.final_sp.mapper.AnimalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AnimalMapperTest {

    @Autowired
    private AnimalMapper animalMapper;

    @Test
    public void testAnimalMapper() {
        Animal animal = new Animal();
        animal.setId(1L);
        animal.setName("Рекс");

        AnimalDto dto = animalMapper.toDto(animal);
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("Рекс", dto.getNameDto());

        AnimalDto dto2 = new AnimalDto();
        dto2.setId(2L);
        dto2.setNameDto("Мурка");

        Animal animal2 = animalMapper.toEntity(dto2);
        assertNotNull(animal2);
        assertEquals(2L, animal2.getId());
        assertEquals("Мурка", animal2.getName());
    }
}