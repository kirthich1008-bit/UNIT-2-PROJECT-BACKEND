package com.sk.backend.repositories;

import com.sk.backend.models.Milestones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MilestonesRepository extends JpaRepository<Milestones, Integer> {

    // Custom query method to fetch memories by childName
    List<Milestones> findByChildName(String childName);
}