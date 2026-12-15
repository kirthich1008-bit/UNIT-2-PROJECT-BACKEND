package com.sk.backend.models;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "memories")
public class Memories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String childName;
    private String title;
    private String date;

    @Column(length = 1500)
    private String description;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String photoUrl;

    @ManyToOne
    @JoinColumn(name = "babiesProfiles")
    private BabiesProfiles babiesProfiles;

    // Default constructor required by JPA
    public Memories() {}

    public Memories(String childName, String title, String date, String description, String photoUrl) {
        this.childName = childName;
        this.title = title;
        this.date = date;
        this.description = description;
        this.photoUrl = photoUrl;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getChildName() { return childName; }
    public void setChildName(String childName) { this.childName = childName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }


    @Override
    public String toString() {
        return "Memories{" +
                "id=" + id +
                ", childName='" + childName + '\'' +
                ", title='" + title + '\'' +
                ", date='" + date + '\'' +
                ", description='" + description + '\'' +
                '}'; // Omitted photoUrl to avoid flooding console logs with huge Base64 strings
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Memories memories = (Memories) o;
        return Objects.equals(id, memories.id) &&
                Objects.equals(childName, memories.childName) &&
                Objects.equals(title, memories.title) &&
                Objects.equals(date, memories.date) &&
                Objects.equals(description, memories.description) &&
                Objects.equals(photoUrl, memories.photoUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, childName, title, date, description, photoUrl);
    }
}