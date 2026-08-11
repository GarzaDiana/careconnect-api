package com.diana.clinicappointments.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diana.clinicappointments.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}