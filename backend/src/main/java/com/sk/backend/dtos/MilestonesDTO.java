package com.sk.backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public class MilestonesDTO {

    private Integer id;

    @NotNull(message = "Baby Name is required")
    private String childName;

    @NotBlank(message = "Milestone title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Milestone date is required")
    private LocalDate milestoneDate;

    private String photoUrl;

    // Default constructor
    public MilestonesDTO() {}

    // Parameterized constructor

    public MilestonesDTO(Integer id, String childName,
                         String title, String description,
                         LocalDate milestoneDate,
                         String photoUrl) {

        this.id = id;
        this.childName = childName;
        this.title = title;
        this.description = description;
        this.milestoneDate = milestoneDate;
        this.photoUrl = photoUrl;

    }

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getChildName() {
        return childName;
    }

    public void setChildName(String childName) {
        this.childName = childName;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public LocalDate getMilestoneDate() {

        return milestoneDate;
    }

    public void setMilestoneDate(LocalDate milestoneDate) {

        this.milestoneDate = milestoneDate;
    }

    public String getPhotoUrl() {

        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
