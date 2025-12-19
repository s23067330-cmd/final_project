package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Skill;
import spring_final.final_sp.Repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    @Override
    public List<Skill> getAll() {
        return skillRepository.findAll();
    }

    @Override
    public Skill getById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + id));
    }

    @Override
    public void add(Skill skill) {  // Исправлено: добавлен тип параметра
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }
        skillRepository.save(skill);
    }

    @Override
    public void update(Long id, Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }

        Skill existing = getById(id);

        // Устанавливаем только те поля, которые есть в классе Skill
        existing.setName(skill.getName());
        existing.setSkillDescription(skill.getSkillDescription());
        existing.setCategory(skill.getCategory());

        skillRepository.save(existing);  // Исправлено: используется skillRepository
    }

    @Override
    public void delete(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new RuntimeException("Skill not found with id: " + id);
        }
        skillRepository.deleteById(id);
    }
}