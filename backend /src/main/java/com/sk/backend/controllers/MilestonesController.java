package com.sk.backend.controllers;

import com.sk.backend.models.Milestones;
import com.sk.backend.repositories.MilestonesRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/milestones")
public class MilestonesController {

    @Autowired
    private MilestonesRepository milestonesRepository;

    @GetMapping
    public ResponseEntity<List<Milestones>> findAll() {
        List<Milestones> milestonesList = milestonesRepository.findAll();
        return new ResponseEntity<>(milestonesList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Optional<Milestones> milestoneOptional = milestonesRepository.findById(id);
        if (milestoneOptional.isPresent()) {
            return new ResponseEntity<>(milestoneOptional.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Milestone not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/child/{childName}")
    public ResponseEntity<?> findByChildName(@PathVariable String childName) {
        List<Milestones> milestonesList = milestonesRepository.findByChildName(childName);
        if (!milestonesList.isEmpty()) {
            return new ResponseEntity<>(milestonesList, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No milestones found for child: " + childName, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Milestones> createMilestone(@Valid @RequestBody Milestones newMilestone) {
        Milestones savedMilestone = milestonesRepository.save(newMilestone);
        return new ResponseEntity<>(savedMilestone, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMilestone(@PathVariable Integer id, @RequestBody Milestones updatedDetails) {
        Optional<Milestones> milestoneOptional = milestonesRepository.findById(id);
        if (milestoneOptional.isPresent()) {
            Milestones existingMilestone = milestoneOptional.get();
            existingMilestone.setChildName(updatedDetails.getChildName());
            existingMilestone.setTitle(updatedDetails.getTitle());
            existingMilestone.setDate(updatedDetails.getDate());
            existingMilestone.setDescription(updatedDetails.getDescription());
            existingMilestone.setPhotoUrl(updatedDetails.getPhotoUrl());

            Milestones savedMilestone = milestonesRepository.save(existingMilestone);
            return new ResponseEntity<>(savedMilestone, HttpStatus.OK);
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
}