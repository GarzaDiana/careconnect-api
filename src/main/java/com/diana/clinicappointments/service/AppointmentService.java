package com.diana.clinicappointments.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.diana.clinicappointments.model.Appointment;
import com.diana.clinicappointments.model.Doctor;
import com.diana.clinicappointments.model.Patient;
import com.diana.clinicappointments.repository.AppointmentRepository;
import com.diana.clinicappointments.repository.DoctorRepository;
import com.diana.clinicappointments.repository.PatientRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public List<Appointment> getAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public Appointment createAppointment(Appointment appointment) {

        if (appointment.getPatient() == null
                || appointment.getPatient().getId() == null) {
            return null;
        }

        if (appointment.getDoctor() == null
                || appointment.getDoctor().getId() == null) {
            return null;
        }

        Patient patient = patientRepository
                .findById(appointment.getPatient().getId())
                .orElse(null);

        Doctor doctor = doctorRepository
                .findById(appointment.getDoctor().getId())
                .orElse(null);

        if (patient == null || doctor == null) {
            return null;
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepository.save(appointment);
    }

    public Appointment updateAppointment(
            Long id,
            Appointment updatedAppointment) {

        Appointment existingAppointment =
                appointmentRepository.findById(id).orElse(null);

        if (existingAppointment == null) {
            return null;
        }

        if (updatedAppointment.getPatient() == null
                || updatedAppointment.getPatient().getId() == null) {
            return null;
        }

        if (updatedAppointment.getDoctor() == null
                || updatedAppointment.getDoctor().getId() == null) {
            return null;
        }

        Patient patient = patientRepository
                .findById(updatedAppointment.getPatient().getId())
                .orElse(null);

        Doctor doctor = doctorRepository
                .findById(updatedAppointment.getDoctor().getId())
                .orElse(null);

        if (patient == null || doctor == null) {
            return null;
        }

        existingAppointment.setPatient(patient);
        existingAppointment.setDoctor(doctor);

        existingAppointment.setAppointmentDate(
                updatedAppointment.getAppointmentDate());

        existingAppointment.setAppointmentTime(
                updatedAppointment.getAppointmentTime());

        existingAppointment.setReasonForVisit(
                updatedAppointment.getReasonForVisit());

        existingAppointment.setStatus(
                updatedAppointment.getStatus());

        return appointmentRepository.save(existingAppointment);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}