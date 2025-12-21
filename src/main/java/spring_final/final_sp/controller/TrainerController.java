package spring_final.final_sp.controller;

import spring_final.final_sp.DTO.TrainerDto;
import spring_final.final_sp.Service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    @GetMapping
    public ResponseEntity<List<TrainerDto>> getAll() {
        return new ResponseEntity<>(trainerService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerDto> getById(@PathVariable Long id) {
        return new ResponseEntity<>(trainerService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<TrainerDto> add(@RequestBody TrainerDto trainerDto) {
        return new ResponseEntity<>(trainerService.add(trainerDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerDto> update(@PathVariable Long id, @RequestBody TrainerDto trainerDto) {
        return new ResponseEntity<>(trainerService.update(id, trainerDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trainerService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}