package com.clinic.lab.repo;

import com.clinic.lab.domain.TestOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestOrderRepository extends JpaRepository<TestOrder, Long> {
    List<TestOrder> findByPatient_IdOrderByOrderedAtDesc(Long patientId);
}