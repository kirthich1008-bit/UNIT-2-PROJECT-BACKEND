package com.sk.backend.controllers;

import com.sk.backend.dtos.MilestonesDTO;
import com.sk.backend.models.Milestones;
import com.sk.backend.repositories.MilestonesRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/milestones")
public class MilestonesController {

    @Autowired
    private MilestonesRepository milestonesRepository;

    @GetMapping
    public ResponseEntity<List<MilestonesDTO>> findAll() {
        List<MilestonesDTO> milestonesList = milestonesRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(milestonesList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Optional<Milestones> milestoneOptional = milestonesRepository.findById(id);
        if (milestoneOptional.isPresent()) {
            return new ResponseEntity<>(convertToDTO(milestoneOptional.get()), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Milestone not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/child/{childName}")
    public ResponseEntity<?> findByChildName(@PathVariable String childName) {
        List<MilestonesDTO> milestonesList = milestonesRepository.findByChildName(childName)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        if (!milestonesList.isEmpty()) {
            return new ResponseEntity<>(milestonesList, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No milestones found for child: " + childName, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<MilestonesDTO> createMilestone(@Valid @RequestBody MilestonesDTO newMilestoneDTO) {
        Milestones entity = convertToEntity(newMilestoneDTO);
        Milestones savedMilestone = milestonesRepository.save(entity);
        return new ResponseEntity<>(convertToDTO(savedMilestone), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMilestone(@PathVariable Integer id, @Valid @RequestBody MilestonesDTO updatedDetails) {
        Optional<Milestones> milestoneOptional = milestonesRepository.findById(id);
        if (milestoneOptional.isPresent()) {
            Milestones existingMilestone = milestoneOptional.get();
            existingMilestone.setChildName(updatedDetails.getChildName());
            existingMilestone.setTitle(updatedDetails.getTitle());
            existingMilestone.setDate(updatedDetails.getMilestoneDate() != null ? updatedDetails.getMilestoneDate().toString() : null);
            existingMilestone.setDescription(updatedDetails.getDescription());
            existingMilestone.setPhotoUrl(updatedDetails.getPhotoUrl());

            Milestones savedMilestone = milestonesRepository.save(existingMilestone);
            return new ResponseEntity<>(convertToDTO(savedMilestone), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Milestone not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMilestone(@PathVariable Integer id) {
        if (milestonesRepository.existsById(id)) {
            milestonesRepository.deleteById(id);
            return new ResponseEntity<>("Milestone deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Milestone not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    // --- Helper Mapping Methods ---

    private MilestonesDTO convertToDTO(Milestones entity) {
        MilestonesDTO dto = new MilestonesDTO();
        dto.setId(entity.getId());
        dto.setChildName(entity.getChildName());
        dto.setTitle(entity.getTitle());
        if (entity.getDate() != null && !entity.getDate().isEmpty()) {
            dto.setMilestoneDate(java.time.LocalDate.parse(entity.getDate()));
        }
        dto.setDescription(entity.getDescription());
        dto.setPhotoUrl(entity.getPhotoUrl());
        return dto;
    }

    // In convertToEntity:
    private Milestones convertToEntity(MilestonesDTO dto) {
        Milestones entity = new Milestones();
        entity.setChildName(dto.getChildName());
        entity.setTitle(dto.getTitle());
        entity.setDate(dto.getMilestoneDate() != null ? dto.getMilestoneDate().toString() : null);
        entity.setDescription(dto.getDescription());
        entity.setPhotoUrl(dto.getPhotoUrl());
        return entity;
    }

}