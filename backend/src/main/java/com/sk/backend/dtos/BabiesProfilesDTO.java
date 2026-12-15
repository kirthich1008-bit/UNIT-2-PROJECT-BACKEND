package com.sk.backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public class BabiesProfilesDTO {

        private Integer id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 15, message = "Name must be 2-15 characters long")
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

        public BabiesProfilesDTO() {
        }

        public BabiesProfilesDTO(String name, String nickName, String dob, String state, String time,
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
    }
