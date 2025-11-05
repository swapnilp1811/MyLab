package com.clinic.lab.repo;

import com.clinic.lab.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestReportRepository extends JpaRepository<TestReport, Long> {
}