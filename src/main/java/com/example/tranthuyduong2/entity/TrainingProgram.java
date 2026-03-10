package com.example.tranthuyduong2.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "training_programs")
public class TrainingProgram {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "program_code", nullable = false)
    private String programCode;

    @Column(name = "program_name")
    private String programName;

    @Column(name = "major_id")
    private UUID majorId;

    @Column(name = "course_year")
    private Integer courseYear;

    @Column(name = "duration_years")
    private Integer durationYears;

    @Column(name = "degree_type")
    private String degreeType;

    @Column(name = "total_credits")
    private Integer totalCredits;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;

    private Integer status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ===== Getter Setter =====

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getProgramCode() { return programCode; }
    public void setProgramCode(String programCode) { this.programCode = programCode; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public UUID getMajorId() { return majorId; }
    public void setMajorId(UUID majorId) { this.majorId = majorId; }

    public Integer getCourseYear() { return courseYear; }
    public void setCourseYear(Integer courseYear) { this.courseYear = courseYear; }

    public Integer getDurationYears() { return durationYears; }
    public void setDurationYears(Integer durationYears) { this.durationYears = durationYears; }

    public String getDegreeType() { return degreeType; }
    public void setDegreeType(String degreeType) { this.degreeType = degreeType; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}