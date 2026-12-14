package com.sk.backend.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Objects;

@Entity
@Table(name = "milestones")
public class Milestones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String childName;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 15, message = "Name must be 2-15 characters long")
    private String title;

    private String date;

    @NotBlank(message = "Description is required")
    @Size(min = 2, max = 1000, message = "Name must be 2-1000 characters long")
    private String description;

    private String photoUrl;


    @ManyToOne
    @JoinColumn(name = "baby_id")
    private BabiesProfiles babiesProfiles;

    // Default constructor required by JPA
    public Milestones() {
    }
    public Milestones(String childName, String title, String date, String description, String photoUrl) {
        this.childName = childName;
        this.title = title;
        this.date = date;
        this.description = description;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    @Override
    public String toString() {
        return "Milestones{" +
                "id=" + id +
                ", childName='" + childName + '\'' +
                ", title='" + title + '\'' +
                ", date='" + date + '\'' +
                ", description='" + description + '\'' +
                ", photoUrl='" + photoUrl + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Milestones that = (Milestones) o;
        return Objects.equals(id, that.id) && Objects.equals(childName, that.childName) && Objects.equals(title, that.title) && Objects.equals(date, that.date) && Objects.equals(description, that.description) && Objects.equals(photoUrl, that.photoUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, childName, title, date, description, photoUrl);
    }
}
