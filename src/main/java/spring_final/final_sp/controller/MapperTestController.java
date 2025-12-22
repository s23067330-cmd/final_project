package spring_final.final_sp.controller;

import spring_final.final_sp.DTO.AnimalDto;
import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Entity.Animal;
import spring_final.final_sp.Entity.Skill;
import spring_final.final_sp.mapper.AnimalMapper;
import spring_final.final_sp.mapper.SkillMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test/mappers")
@RequiredArgsConstructor
public class MapperTestController {

    private final AnimalMapper animalMapper;
    private final SkillMapper skillMapper;

    @GetMapping("/animal")
    public String testAnimalMapper() {
        try {
            // Тест AnimalMapper
            Animal animal = new Animal();
            animal.setId(1L);
            animal.setName("Lion");

            AnimalDto dto = animalMapper.toDto(animal);
            Animal entity = animalMapper.toEntity(dto);

            boolean success = entity.getId().equals(animal.getId()) &&
                    entity.getName().equals(animal.getName());

            return "AnimalMapper test: " + (success ? "PASSED" : "FAILED") +
                    " | DTO: " + dto;
        } catch (Exception e) {
            return "AnimalMapper test: FAILED with error: " + e.getMessage();
        }
    }

    @GetMapping("/skill")
    public String testSkillMapper() {
        try {
            // Тест SkillMapper
            Skill skill = new Skill();
            skill.setId(1L);
            skill.setName("Java Programming");
            skill.setSkillDescription("Backend development");
            skill.setCategory("Programming");

            SkillDto dto = skillMapper.toDto(skill);
            Skill entity = skillMapper.toEntity(dto);

            boolean success = entity.getId().equals(skill.getId()) &&
                    entity.getName().equals(skill.getName()) &&
                    entity.getSkillDescription().equals(skill.getSkillDescription()) &&
                    entity.getCategory().equals(skill.getCategory());

            return "SkillMapper test: " + (success ? "PASSED" : "FAILED") +
                    " | DTO: " + dto;
        } catch (Exception e) {
            return "SkillMapper test: FAILED with error: " + e.getMessage();
        }
    }

    @GetMapping("/all")
    public String testAllMappers() {
        StringBuilder result = new StringBuilder();

        result.append(testAnimalMapper()).append("\n");
        result.append(testSkillMapper()).append("\n");

        return result.toString();
    }
}