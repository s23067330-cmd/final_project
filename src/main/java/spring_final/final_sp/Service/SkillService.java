package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Skill;
import java.util.List;

public interface SkillService {
    List<Skill> getAll();
    Skill getById(Long id);
    Skill add(Skill skill);
    Skill update(Long id, Skill skill);
    Boolean delete(Long id);
}