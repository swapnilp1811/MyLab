package com.clinic.lab.repo;

import com.clinic.lab.domain.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    Optional<TestResult> findByReportIdAndParameterId(Long reportId, Long parameterId);
}
