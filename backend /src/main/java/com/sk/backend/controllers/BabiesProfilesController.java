package com.sk.backend.controllers;

import com.sk.backend.models.BabiesProfiles;
import com.sk.backend.repositories.BabiesProfilesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profiles")
@CrossOrigin(origins = "http://localhost:5173")
public class BabiesProfilesController {

    @Autowired
    private BabiesProfilesRepository babiesProfilesRepository;

    // GET all profiles
    @GetMapping("/all")
    public ResponseEntity<List<BabiesProfiles>> findAll() {
        List<BabiesProfiles> profiles = babiesProfilesRepository.findAll();
        return new ResponseEntity<>(profiles, HttpStatus.OK);
    }

    // GET single profile by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Optional<BabiesProfiles> profile = babiesProfilesRepository.findById(id);
        if (profile.isPresent()) {
            return new ResponseEntity<>(profile.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Profile not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    // POST create a new profile
    @PostMapping("/add")
    public ResponseEntity<BabiesProfiles> createProfile(@RequestBody BabiesProfiles profile) {
        BabiesProfiles savedProfile = babiesProfilesRepository.save(profile);
        return new ResponseEntity<>(savedProfile, HttpStatus.CREATED);
    }

    // PUT update an existing profile
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Integer id, @RequestBody BabiesProfiles updatedDetails) {
        Optional<BabiesProfiles> optionalProfile = babiesProfilesRepository.findById(id);

        if (optionalProfile.isPresent()) {
            BabiesProfiles existing = optionalProfile.get();
            existing.setName(updatedDetails.getName());
            existing.setNickName(updatedDetails.getNickName());
            existing.setDob(updatedDetails.getDob());
            existing.setState(updatedDetails.getState());
            existing.setTime(updatedDetails.getTime());
            existing.setPlace(updatedDetails.getPlace());
            existing.setHospital(updatedDetails.getHospital());
            existing.setDeliveredDoctor(updatedDetails.getDeliveredDoctor());
            existing.setBirthWeight(updatedDetails.getBirthWeight());
            existing.setPediatrician(updatedDetails.getPediatrician());
            existing.setPresentAge(updatedDetails.getPresentAge());
            existing.setHomeAddress(updatedDetails.getHomeAddress());

            BabiesProfiles saved = babiesProfilesRepository.save(existing);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Profile not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    // DELETE a profile
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProfile(@PathVariable Integer id) {
        if (babiesProfilesRepository.existsById(id)) {
            babiesProfilesRepository.deleteById(id);
            return new ResponseEntity<>("Profile deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Profile not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }
}