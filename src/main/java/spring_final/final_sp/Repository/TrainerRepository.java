package spring_final.final_sp.Repository;

import spring_final.final_sp.Entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}