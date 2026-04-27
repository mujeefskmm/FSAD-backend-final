package com.workshop.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "workshops")
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String trainer;
    private String date;
    private String description;

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTrainer() { return trainer; }
    public String getDate() { return date; }
    public String getDescription() { return description; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setTrainer(String trainer) { this.trainer = trainer; }
    public void setDate(String date) { this.date = date; }
    public void setDescription(String description) { this.description = description; }
}