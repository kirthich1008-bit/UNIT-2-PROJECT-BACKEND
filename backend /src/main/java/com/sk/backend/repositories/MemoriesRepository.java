package com.sk.backend.repositories;

import com.sk.backend.models.Memories;
import com.sk.backend.models.Milestones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MemoriesRepository extends JpaRepository<Memories, Integer> {

    // Custom query method to fetch memories by childName
    List<Memories> findByChildName(String childName);
}