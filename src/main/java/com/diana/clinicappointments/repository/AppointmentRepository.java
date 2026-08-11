package com.diana.clinicappointments.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diana.clinicappointments.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);
}