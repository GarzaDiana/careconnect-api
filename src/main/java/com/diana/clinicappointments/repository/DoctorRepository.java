package com.diana.clinicappointments.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diana.clinicappointments.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}