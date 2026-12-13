package com.sk.backend.controllers;

import com.sk.backend.models.Memories;
import com.sk.backend.repositories.MemoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/memories")
public class MemoriesController {

    @Autowired
    private MemoriesRepository memoriesRepository;

    @GetMapping
    public ResponseEntity<List<Memories>> findAll() {
        List<Memories> memoriesList = memoriesRepository.findAll();
        return new ResponseEntity<>(memoriesList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Optional<Memories> memoryOptional = memoriesRepository.findById(id);
        if (memoryOptional.isPresent()) {
            return new ResponseEntity<>(memoryOptional.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Memory not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/child/{childName}")
    public ResponseEntity<?> findByChildName(@PathVariable String childName) {
        List<Memories> memoriesList = memoriesRepository.findByChildName(childName);
        if (!memoriesList.isEmpty()) {
            return new ResponseEntity<>(memoriesList, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No memories found for child: " + childName, HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping
    public ResponseEntity<Memories> createMemory(@RequestBody Memories newMemory) {
        Memories savedMemory = memoriesRepository.save(newMemory);
        return new ResponseEntity<>(savedMemory, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMemory(@PathVariable Integer id, @RequestBody Memories updatedDetails) {
        Optional<Memories> memoryOptional = memoriesRepository.findById(id);
        if (memoryOptional.isPresent()) {
            Memories existingMemory = memoryOptional.get();
            existingMemory.setChildName(updatedDetails.getChildName());
            existingMemory.setTitle(updatedDetails.getTitle());
            existingMemory.setDate(updatedDetails.getDate());
            existingMemory.setDescription(updatedDetails.getDescription());
            existingMemory.setPhotoUrl(updatedDetails.getPhotoUrl());

            Memories savedMemory = memoriesRepository.save(existingMemory);
            return new ResponseEntity<>(savedMemory, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Memory not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMemory(@PathVariable Integer id) {
        if (memoriesRepository.existsById(id)) {
            memoriesRepository.deleteById(id);
            return new ResponseEntity<>("Memory deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Memory not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }
}