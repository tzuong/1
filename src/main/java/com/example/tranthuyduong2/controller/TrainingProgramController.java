package com.example.tranthuyduong2.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

import com.example.tranthuyduong2.entity.TrainingProgram;
import com.example.tranthuyduong2.repository.TrainingProgramRepository;

@RestController
@RequestMapping("/api/training-programs")
@CrossOrigin
public class TrainingProgramController {

    private final TrainingProgramRepository repository;

    // Constructor injection (không dùng Lombok)
    public TrainingProgramController(TrainingProgramRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TrainingProgram> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public TrainingProgram create(@RequestBody TrainingProgram program) {
        return repository.save(program);
    }

    @PutMapping("/{id}")
    public TrainingProgram update(@PathVariable UUID id,
                                  @RequestBody TrainingProgram program) {
        program.setId(id);
        return repository.save(program);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        repository.deleteById(id);
    }
}