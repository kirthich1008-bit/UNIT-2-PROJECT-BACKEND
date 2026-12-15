package com.sk.backend.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class MemoriesDTO {

    private Integer id;

    @NotBlank(message = "Baby Name is required")
    private String childName;

    @NotBlank(message = "Memory title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @NotBlank(message = "Memory date is required")
    private String memoryDate;

    @Lob
    @Column(name = "photo_url", columnDefinition = "LONGTEXT")
    private String photoUrl;

    // Default constructor
    public MemoriesDTO() {
    }

    // Parameterized constructor
    public MemoriesDTO(Integer id, String childName,
                       String title, String description,
                       String memoryDate,
                       String photoUrl) {
        this.id = id;
        this.childName = childName;
        this.title = title;
        this.description = description;
        this.memoryDate = memoryDate;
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

    public String getMemoryDate() {
        return memoryDate;
    }

    public void setMemoryDate(String memoryDate) {
        this.memoryDate = memoryDate;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}