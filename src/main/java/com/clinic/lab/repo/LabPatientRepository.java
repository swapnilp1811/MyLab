package com.clinic.lab.repo;

import com.clinic.lab.domain.LabPatient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabPatientRepository extends JpaRepository<LabPatient, Long> {
    @Query("select p from LabPatient p where (:q is null or :q = '' or " +
            " lower(p.patientCode) like lower(concat('%',:q,'%')) or " +
            " lower(p.firstName) like lower(concat('%',:q,'%')) or " +
            " lower(p.lastName) like lower(concat('%',:q,'%')) or " +
            " lower(p.contact.phone) like lower(concat('%',:q,'%')))")
    List<LabPatient> search(String q);
}