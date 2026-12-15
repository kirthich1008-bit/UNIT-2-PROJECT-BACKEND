package com.sk.backend.repositories;

import com.sk.backend.models.Letters;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LettersRepository extends JpaRepository<Letters, Integer> {
    List<Letters> findByChildName(String childName);
}
