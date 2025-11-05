package com.clinic.lab.repo;

import com.clinic.lab.domain.TestOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestOrderItemRepository extends JpaRepository<TestOrderItem, Long> {
}