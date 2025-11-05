package com.clinic.lab.repo;

import com.clinic.lab.domain.TestParameter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestParameterRepository extends JpaRepository<TestParameter, Long> {
}