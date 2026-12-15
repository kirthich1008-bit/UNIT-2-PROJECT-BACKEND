package com.sk.backend.controllers;

import com.sk.backend.dtos.LettersDTO;
import com.sk.backend.exceptions.ResourceNotFoundException;
import com.sk.backend.models.Letters;
import com.sk.backend.repositories.LettersRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/letters")
@CrossOrigin(origins = "http://localhost:5173")
public class LettersController {

    @Autowired
    private LettersRepository lettersRepository;

    private LettersDTO convertToDTO(Letters letter) {
        return new LettersDTO(
                letter.getId(),
                letter.getChildName(),
                letter.getTitle(),
                letter.getLetterDate() != null ? letter.getLetterDate().toString() : null,
                letter.getDetails()
        );
    }

    @GetMapping
    public ResponseEntity<List<LettersDTO>> findAll() {
        List<LettersDTO> dtoList = lettersRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/child/{childName}")
    public ResponseEntity<List<LettersDTO>> findByChildName(@PathVariable String childName) {
        List<LettersDTO> dtoList = lettersRepository.findByChildName(childName)
                .stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok(dtoList);
    }

    @PostMapping
    public ResponseEntity<LettersDTO> addLetter(@Valid @RequestBody LettersDTO dto) {
        Letters letter = new Letters();
        letter.setChildName(dto.getChildName());
        letter.setTitle(dto.getTitle());
        letter.setLetterDate(LocalDate.parse(dto.getLetterDate()));
        letter.setDetails(dto.getDetails());

        Letters saved = lettersRepository.save(letter);
        return new ResponseEntity<>(convertToDTO(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LettersDTO> updateLetter(@PathVariable Integer id, @Valid @RequestBody LettersDTO dto) {
        Letters existing = lettersRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Letter not found with id: " + id));

        existing.setChildName(dto.getChildName());
        existing.setTitle(dto.getTitle());
        existing.setLetterDate(LocalDate.parse(dto.getLetterDate()));
        existing.setDetails(dto.getDetails());

        Letters updated = lettersRepository.save(existing);
        return ResponseEntity.ok(convertToDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLetter(@PathVariable Integer id) {
        Letters existing = lettersRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Letter not found with id: " + id));

        lettersRepository.delete(existing);
        return ResponseEntity.noContent().build();
    }
}
