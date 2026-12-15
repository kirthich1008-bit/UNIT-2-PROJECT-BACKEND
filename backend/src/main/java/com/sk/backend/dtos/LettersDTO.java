package com.sk.backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LettersDTO {

    private Integer id;

    @NotBlank(message = "Child name is required")
    private String childName;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Letter date is required")
    private String letterDate;

    @NotBlank(message = "Letter details are required")
    @Size(max = 1500, message = "Details cannot exceed 1500 characters")
    private String details;

    public LettersDTO() {
    }

    public LettersDTO(Integer id, String childName, String title, String letterDate, String details) {
        this.id = id;
        this.childName = childName;
        this.title = title;
        this.letterDate = letterDate;
        this.details = details;
    }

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

    public String getLetterDate() {
        return letterDate;
    }

    public void setLetterDate(String letterDate) {
        this.letterDate = letterDate;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}