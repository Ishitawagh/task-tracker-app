package com.example.task_tracker.model;

import jakarta.validation.constraints.NotBlank;

public class Task {
    private Long id;

    @NotBlank
    private String description;

    public Task() {}
    public Task(Long id, String description) {
        this.id = id;
        this.description = description;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
