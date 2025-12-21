package spring_final.final_sp.controller;

import spring_final.final_sp.DTO.SkillDto;
import spring_final.final_sp.Service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    @GetMapping
    public ResponseEntity<List<SkillDto>> getAll() {
        return new ResponseEntity<>(skillService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SkillDto> getById(@PathVariable Long id) {
        return new ResponseEntity<>(skillService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<SkillDto> add(@RequestBody SkillDto skillDto) {
        return new ResponseEntity<>(skillService.add(skillDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SkillDto> update(@PathVariable Long id, @RequestBody SkillDto skillDto) {
        return new ResponseEntity<>(skillService.update(id, skillDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}