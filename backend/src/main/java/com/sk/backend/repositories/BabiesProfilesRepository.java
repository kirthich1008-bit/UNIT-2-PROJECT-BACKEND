package com.sk.backend.repositories;

import com.sk.backend.models.BabiesProfiles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BabiesProfilesRepository extends JpaRepository<BabiesProfiles, Integer> {
}