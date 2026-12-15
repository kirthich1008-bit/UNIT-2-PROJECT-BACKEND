package com.sk.backend.controllers;

import com.sk.backend.dtos.MemoriesDTO;
import com.sk.backend.exceptions.ResourceNotFoundException;
import com.sk.backend.models.Memories;
import com.sk.backend.repositories.MemoriesRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/memories")
@CrossOrigin(origins = "http://localhost:5173")
public class MemoriesController {

    @Autowired
    private MemoriesRepository memoriesRepository;

    // Get all memories
    @GetMapping
    public ResponseEntity<List<MemoriesDTO>> findAll() {
        List<MemoriesDTO> memories = memoriesRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(memories);
    }

    // Get memory by ID
    @GetMapping("/{id}")
    public ResponseEntity<MemoriesDTO> findById(@PathVariable Integer id) {
        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Memory not found with id: " + id));
        return ResponseEntity.ok(convertToDTO(memory));
    }

    // Get memories by child name
    @GetMapping("/child/{childName}")
    public ResponseEntity<List<MemoriesDTO>> findByChildName(@PathVariable String childName) {
        List<MemoriesDTO> memories = memoriesRepository.findByChildName(childName)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(memories);
    }

    // Add new memory
    @PostMapping
    public ResponseEntity<MemoriesDTO> createMemory(@Valid @RequestBody MemoriesDTO memoryDTO) {
        Memories entity = convertToEntity(memoryDTO);
        Memories savedMemory = memoriesRepository.save(entity);
        return new ResponseEntity<>(convertToDTO(savedMemory), HttpStatus.CREATED);
    }

    // Update memory
    @PutMapping("/{id}")
    public ResponseEntity<MemoriesDTO> updateMemory(
            @PathVariable Integer id,
            @Valid @RequestBody MemoriesDTO memoryDetails) {

        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Memory not found with id: " + id));

        memory.setChildName(memoryDetails.getChildName());
        memory.setTitle(memoryDetails.getTitle());
        memory.setDate(memoryDetails.getMemoryDate());
        memory.setDescription(memoryDetails.getDescription());
        memory.setPhotoUrl(memoryDetails.getPhotoUrl());

        Memories updatedMemory = memoriesRepository.save(memory);
        return ResponseEntity.ok(convertToDTO(updatedMemory));
    }

    // Delete memory
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMemory(@PathVariable Integer id) {
        Memories memory = memoriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Memory not found with id: " + id));

        memoriesRepository.delete(memory);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }



    private MemoriesDTO convertToDTO(Memories entity) {
        MemoriesDTO dto = new MemoriesDTO();
        dto.setId(entity.getId());
        dto.setChildName(entity.getChildName());
        dto.setTitle(entity.getTitle());
        dto.setMemoryDate(entity.getDate());
        dto.setDescription(entity.getDescription());
        dto.setPhotoUrl(entity.getPhotoUrl());
        return dto;
    }

    private Memories convertToEntity(MemoriesDTO dto) {
        Memories entity = new Memories();
        entity.setChildName(dto.getChildName());
        entity.setTitle(dto.getTitle());
        entity.setDate(dto.getMemoryDate());
        entity.setDescription(dto.getDescription());
        entity.setPhotoUrl(dto.getPhotoUrl());
        return entity;
    }
}
