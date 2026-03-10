package com.example.tranthuyduong2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tranthuyduong2.entity.TrainingProgram;
import java.util.UUID;

public interface TrainingProgramRepository 
        extends JpaRepository<TrainingProgram, UUID> {
}