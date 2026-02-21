package com.medvault.repository;

import com.medvault.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPatientIdOrderByUploadedAtDesc(Long patientId);

    List<MedicalRecord> findByPatientIdAndConsentGrantedTrue(Long patientId);
}
