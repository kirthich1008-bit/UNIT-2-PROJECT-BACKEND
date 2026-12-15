package com.sk.backend.controllers;

import com.sk.backend.dtos.BabiesProfilesDTO;
import com.sk.backend.models.BabiesProfiles;
import com.sk.backend.repositories.BabiesProfilesRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/profiles")
@CrossOrigin(origins = "http://localhost:5173")
public class BabiesProfilesController {

    @Autowired
    private BabiesProfilesRepository babiesProfilesRepository;

    // GET all profiles as DTOs
    @GetMapping("/all")
    public ResponseEntity<List<BabiesProfilesDTO>> findAll() {
        List<BabiesProfilesDTO> profiles = babiesProfilesRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(profiles, HttpStatus.OK);
    }

    // GET single profile by ID as DTO
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Optional<BabiesProfiles> profile = babiesProfilesRepository.findById(id);
        if (profile.isPresent()) {
            return new ResponseEntity<>(convertToDTO(profile.get()), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Profile not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    // POST create a new profile using DTO
    @PostMapping("/add")
    public ResponseEntity<BabiesProfilesDTO> createProfile(@Valid @RequestBody BabiesProfilesDTO profileDTO) {
        BabiesProfiles entity = convertToEntity(profileDTO);
        BabiesProfiles savedProfile = babiesProfilesRepository.save(entity);
        return new ResponseEntity<>(convertToDTO(savedProfile), HttpStatus.CREATED);
    }

    // PUT update an existing profile using DTO
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Integer id, @Valid @RequestBody BabiesProfilesDTO updatedDetails) {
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
            return new ResponseEntity<>(convertToDTO(saved), HttpStatus.OK);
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

    private BabiesProfilesDTO convertToDTO(BabiesProfiles entity) {
        BabiesProfilesDTO dto = new BabiesProfilesDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setNickName(entity.getNickName());
        dto.setDob(entity.getDob());
        dto.setState(entity.getState());
        dto.setTime(entity.getTime());
        dto.setPlace(entity.getPlace());
        dto.setHospital(entity.getHospital());
        dto.setDeliveredDoctor(entity.getDeliveredDoctor());
        dto.setBirthWeight(entity.getBirthWeight());
        dto.setPediatrician(entity.getPediatrician());
        dto.setPresentAge(entity.getPresentAge());
        dto.setHomeAddress(entity.getHomeAddress());
        return dto;
    }

    private BabiesProfiles convertToEntity(BabiesProfilesDTO dto) {
        BabiesProfiles entity = new BabiesProfiles();
        entity.setName(dto.getName());
        entity.setNickName(dto.getNickName());
        entity.setDob(dto.getDob());
        entity.setState(dto.getState());
        entity.setTime(dto.getTime());
        entity.setPlace(dto.getPlace());
        entity.setHospital(dto.getHospital());
        entity.setDeliveredDoctor(dto.getDeliveredDoctor());
        entity.setBirthWeight(dto.getBirthWeight());
        entity.setPediatrician(dto.getPediatrician());
        entity.setPresentAge(dto.getPresentAge());
        entity.setHomeAddress(dto.getHomeAddress());
        return entity;
    }
}