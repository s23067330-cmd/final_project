package spring_final.final_sp.Service;

import spring_final.final_sp.Entity.Skill;
import java.util.List;

public interface SkillService {
    List<Skill> getAll();

    Skill getById(Long id);

    void add(Skill skill);

    void update(Long id, Skill skill);

    void delete(Long id);
}