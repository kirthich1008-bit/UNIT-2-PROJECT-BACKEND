package com.sk.backend.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "letters")
public class Letters {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String childName;
    private String title;
    private LocalDate letterDate;
    private String details;

    @ManyToOne
    @JoinColumn(name = "babiesProfiles")
    private BabiesProfiles babiesProfiles;

    public Letters() {
    }

    public Letters(String childName, String title, LocalDate letterDate, String details) {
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

    public LocalDate getLetterDate() {
        return letterDate;
    }

    public void setLetterDate(LocalDate letterDate) {
        this.letterDate = letterDate;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public BabiesProfiles getBabiesProfiles() {
        return babiesProfiles;
    }
    public void setBabiesProfiles(BabiesProfiles babiesProfiles) {
        this.babiesProfiles = babiesProfiles;
    }

    @Override
    public String toString() {
        return "Letters{" +
                "id=" + id +
                ", childName='" + childName + '\'' +
                ", title='" + title + '\'' +
                ", letterDate=" + letterDate +
                ", details='" + details + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Letters letters = (Letters) o;
        return Objects.equals(id, letters.id) && Objects.equals(childName, letters.childName) && Objects.equals(title, letters.title) && Objects.equals(letterDate, letters.letterDate) && Objects.equals(details, letters.details);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, childName, title, letterDate, details);
    }
}
