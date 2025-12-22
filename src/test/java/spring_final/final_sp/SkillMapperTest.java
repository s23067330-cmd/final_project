package spring_final.final_sp;

import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Entity.Skill;
import spring_final.final_sp.mapper.SkillMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class SkillMapperTest {

    @Autowired
    private SkillMapper skillMapper;

    @Test
    void toDtoTest() {
        Skill ent = new Skill(1L, "Бег", "передвижение", "Физические");
        SkillDto dto = skillMapper.toDto(ent);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getNameDTO());

        Assertions.assertEquals(ent.getId(), dto.getId());
        Assertions.assertEquals(ent.getName(), dto.getNameDTO());
    }

    @Test
    void toEntityTest() {
        SkillDto dto = new SkillDto(1L, "Бег", "передвижение", "Физические");
        Skill ent = skillMapper.toEntity(dto);

        Assertions.assertNotNull(ent);
        Assertions.assertNotNull(ent.getId());
        Assertions.assertNotNull(ent.getName());

        Assertions.assertEquals(dto.getId(), ent.getId());
        Assertions.assertEquals(dto.getNameDTO(), ent.getName());
    }

    @Test
    void toDtoListTest() {
        List<Skill> ents = new ArrayList<>();
        ents.add(new Skill(1L, "Бег", "передвижение", "Физические"));
        ents.add(new Skill(2L, "Плавание", "Передвижение в воде", "Физические"));
        ents.add(new Skill(3L, "Команды", "Выполнение основных команд", "Дрессировка"));

        List<SkillDto> dtos = skillMapper.toDtoList(ents);

        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());
        Assertions.assertEquals(ents.size(), dtos.size());

        for (int i = 0; i < ents.size(); i++) {
            Skill ent = ents.get(i);
            SkillDto dto = skillMapper.toDto(ent);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getNameDTO());

            Assertions.assertEquals(ent.getId(), dto.getId());
            Assertions.assertEquals(ent.getName(), dto.getNameDTO());
        }
    }
}