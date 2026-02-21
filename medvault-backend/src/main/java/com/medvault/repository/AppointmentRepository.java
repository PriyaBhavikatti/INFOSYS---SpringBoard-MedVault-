package com.medvault.repository;

import com.medvault.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientIdOrderByCreatedAtDesc(Long patientId);

    List<Appointment> findByDoctorIdOrderByCreatedAtDesc(Long doctorId);

    List<Appointment> findByDoctorIdAndStatus(Long doctorId, Appointment.Status status);

    List<Appointment> findByDoctorIdAndDateOrderByTime(Long doctorId, String date);
}
