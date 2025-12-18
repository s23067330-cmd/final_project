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
                .orElseThrow(() -> new RuntimeException("Skill not found"));
    }

    @Override
    public Skill add(Skill skill) {
        return skillRepository.save(skill);
    }

    @Override
    public Skill update(Long id, Skill skill) {
        Skill existing = getById(id);
        existing.setName(skill.getName());
        existing.setCategory(skill.getCategory());
        return skillRepository.save(existing);
    }

    @Override
    public Boolean delete(Long id) {
        skillRepository.deleteById(id);
        return true;
    }
}