package com.clinic.lab.repo;

import com.clinic.lab.domain.LaboratoryTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LaboratoryTestRepository extends JpaRepository<LaboratoryTest, Long> {
    Optional<LaboratoryTest> findByCodeIgnoreCase(String code);
}