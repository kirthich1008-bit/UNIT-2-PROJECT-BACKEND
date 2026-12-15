package com.sk.backend.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "babies_profiles")
public class BabiesProfiles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String nickName;
    private String dob;
    private String state;
    private String time;
    private String place;
    private String hospital;
    private String deliveredDoctor;
    private String birthWeight;
    private String pediatrician;
    private String presentAge;
    private String homeAddress;

    @OneToMany(mappedBy = "babiesProfiles",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @JsonIgnore
    private List<Memories> memories = new ArrayList<>();

    @OneToMany(mappedBy = "babiesProfiles",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @JsonIgnore
    private List<Milestones> milestones = new ArrayList<>();

    @OneToMany(mappedBy = "babiesProfiles",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @JsonIgnore
    private List<Letters> letters = new ArrayList<>();

    public BabiesProfiles() {
    }

    public BabiesProfiles(String name, String nickName, String dob, String state, String time,
                          String place, String hospital, String deliveredDoctor, String birthWeight,
                          String pediatrician, String presentAge, String homeAddress) {
        this.name = name;
        this.nickName = nickName;
        this.dob = dob;
        this.state = state;
        this.time = time;
        this.place = place;
        this.hospital = hospital;
        this.deliveredDoctor = deliveredDoctor;
        this.birthWeight = birthWeight;
        this.pediatrician = pediatrician;
        this.presentAge = presentAge;
        this.homeAddress = homeAddress;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNickName() { return nickName; }
    public void setNickName(String nickName) { this.nickName = nickName; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }

    public String getHospital() { return hospital; }
    public void setHospital(String hospital) { this.hospital = hospital; }

    public String getDeliveredDoctor() { return deliveredDoctor; }
    public void setDeliveredDoctor(String deliveredDoctor) { this.deliveredDoctor = deliveredDoctor; }

    public String getBirthWeight() { return birthWeight; }
    public void setBirthWeight(String birthWeight) { this.birthWeight = birthWeight; }

    public String getPediatrician() { return pediatrician; }
    public void setPediatrician(String pediatrician) { this.pediatrician = pediatrician; }

    public String getPresentAge() { return presentAge; }
    public void setPresentAge(String presentAge) { this.presentAge = presentAge; }

    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }

    public List<Memories> getMemories() { return memories; }
    public void setMemories(List<Memories> memories) { this.memories = memories; }

    public List<Milestones> getMilestones() { return milestones; }
    public void setMilestones(List<Milestones> milestones) { this.milestones = milestones; }

    public List<Letters> getLetters() { return letters; }
    public void setLetters(List<Letters> letters) { this.letters = letters; }


    @Override
    public String toString() {
        return "BabiesProfiles{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", nickName='" + nickName + '\'' +
                ", dob='" + dob + '\'' +
                ", state='" + state + '\'' +
                ", time='" + time + '\'' +
                ", place='" + place + '\'' +
                ", hospital='" + hospital + '\'' +
                ", deliveredDoctor='" + deliveredDoctor + '\'' +
                ", birthWeight='" + birthWeight + '\'' +
                ", pediatrician='" + pediatrician + '\'' +
                ", presentAge='" + presentAge + '\'' +
                ", homeAddress='" + homeAddress + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BabiesProfiles that = (BabiesProfiles) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(nickName, that.nickName) && Objects.equals(dob, that.dob) && Objects.equals(state, that.state) && Objects.equals(time, that.time) && Objects.equals(place, that.place) && Objects.equals(hospital, that.hospital) && Objects.equals(deliveredDoctor, that.deliveredDoctor) && Objects.equals(birthWeight, that.birthWeight) && Objects.equals(pediatrician, that.pediatrician) && Objects.equals(presentAge, that.presentAge) && Objects.equals(homeAddress, that.homeAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, nickName, dob, state, time, place, hospital, deliveredDoctor, birthWeight, pediatrician, presentAge, homeAddress);
    }
}
