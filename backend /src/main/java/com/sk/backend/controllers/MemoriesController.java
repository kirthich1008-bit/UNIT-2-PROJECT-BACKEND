package com.sk.backend.controllers;

import com.sk.backend.models.Memories;
import com.sk.backend.repositories.MemoriesRepository;
import com.sk.backend.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memories")
public class MemoriesController {

    @Autowired
    private MemoriesRepository memoriesRepository;

    // Get all memories
    @GetMapping
    public ResponseEntity<List<Memories>> getAllMemories() {
        return ResponseEntity.ok(memoriesRepository.findAll());
    }

    // Get memory by ID
    @GetMapping("/{id}")
    public ResponseEntity<Memories> getMemoryById(@PathVariable Integer id) {
        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Memory not found with id: " + id
                ));
        return ResponseEntity.ok(memory);
    }

    // Get memories by child name
    @GetMapping("/child/{childName}")
    public ResponseEntity<List<Memories>> getMemoriesByChildName(@PathVariable String childName) {
        return ResponseEntity.ok(memoriesRepository.findByChildName(childName));
    }

    // Add new memory
    @PostMapping
    public ResponseEntity<Memories> createMemory(@RequestBody Memories memory) {
        Memories savedMemory = memoriesRepository.save(memory);
        return new ResponseEntity<>(savedMemory, HttpStatus.CREATED);
    }

    // Update memory
    @PutMapping("/{id}")
    public ResponseEntity<Memories> updateMemory(
            @PathVariable Integer id,
            @RequestBody Memories memoryDetails) {
        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Memory not found with id: " + id
                ));

        memory.setChildName(memoryDetails.getChildName());
        memory.setTitle(memoryDetails.getTitle());
        memory.setDate(memoryDetails.getDate());
        memory.setDescription(memoryDetails.getDescription());
        memory.setPhotoUrl(memoryDetails.getPhotoUrl());

        Memories updatedMemory = memoriesRepository.save(memory);
        return ResponseEntity.ok(updatedMemory);
    }

    // Delete memory
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMemory(@PathVariable Integer id) {
        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Memory not found with id: " + id
                ));
        memoriesRepository.delete(memory);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

