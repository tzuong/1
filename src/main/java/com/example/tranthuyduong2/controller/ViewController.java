package com.example.tranthuyduong2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.tranthuyduong2.repository.TrainingProgramRepository;

@Controller
public class ViewController {

    private final TrainingProgramRepository repository;

    public ViewController(TrainingProgramRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/programs")
    public String viewPrograms(Model model) {
        model.addAttribute("programs", repository.findAll());
        return "programs";
    }
}