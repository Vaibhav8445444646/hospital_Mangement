package com.DoctorPatientApp.Service;

import com.DoctorPatientApp.Model.AppointmentStatus;
import com.DoctorPatientApp.Model.Doctor;
import com.DoctorPatientApp.Model.Patient;
import com.DoctorPatientApp.Repository.DoctorRepo;
import com.DoctorPatientApp.Repository.PatientRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class DoctorService {
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;
    
    public DoctorService(DoctorRepo doctorRepo, PatientRepo patientRepo){
        this.doctorRepo=doctorRepo;
        this.patientRepo=patientRepo;
    }
    public Doctor create(Doctor doctor) throws Exception {
        if( doctor.getName()!=null && doctor.getName().length()>5) {
            return doctorRepo.save(doctor);
        }
        throw new Exception("Doctor name not valid ");

    }
    public List<Doctor> getDoctors(){
        return doctorRepo.findAll();
    }
    
    public Doctor assignPatientsToDoctor(int doctorId, List<String> patientNames) throws Exception {
        Doctor doctor = doctorRepo.findById(doctorId)
            .orElseThrow(() -> new Exception("Doctor not found with id: " + doctorId));
        
        List<Patient> patients = new ArrayList<>();
        
        for (String patientName : patientNames) {
            Patient patient = patientRepo.findByName(patientName);
            
            if (patient == null) {
                patient = new Patient();
                patient.setName(patientName);
                patient.setDoctor(doctor);
                patient = patientRepo.save(patient);
            } else {
                patient.setDoctor(doctor);
                patientRepo.save(patient);
            }
            
            patients.add(patient);
        }
        
        doctor.setPatientsList(patients);
        return doctorRepo.save(doctor);
    }
    
    public Patient approveAppointment(int doctorId, int patientId) throws Exception {
        Doctor doctor = doctorRepo.findById(doctorId)
            .orElseThrow(() -> new Exception("Doctor not found with id: " + doctorId));
        
        Patient patient = patientRepo.findById(patientId)
            .orElseThrow(() -> new Exception("Patient not found with id: " + patientId));
        
        if (patient.getAppointmentStatus() != AppointmentStatus.PENDING) {
            throw new Exception("Patient does not have a pending appointment request");
        }
        
        if (patient.getDoctor() == null || patient.getDoctor().getId() != doctorId) {
            throw new Exception("Patient is not assigned to this doctor");
        }
        
        patient.setAppointmentStatus(AppointmentStatus.APPROVED);
        
        return patientRepo.save(patient);
    }
    
    public Patient completeAppointment(int doctorId, int patientId) throws Exception {
        Doctor doctor = doctorRepo.findById(doctorId)
            .orElseThrow(() -> new Exception("Doctor not found with id: " + doctorId));
        
        Patient patient = patientRepo.findById(patientId)
            .orElseThrow(() -> new Exception("Patient not found with id: " + patientId));
        
        if (patient.getAppointmentStatus() != AppointmentStatus.APPROVED) {
            throw new Exception("Patient does not have an approved appointment");
        }
        
        if (patient.getDoctor() == null || patient.getDoctor().getId() != doctorId) {
            throw new Exception("Patient is not assigned to this doctor");
        }
        
        patient.setAppointmentStatus(AppointmentStatus.COMPLETED);
        patient.setDoctor(null);
        
        return patientRepo.save(patient);
    }
    
    public String deleteDoctorById(int doctorId) throws Exception {
        Doctor doctor = doctorRepo.findById(doctorId)
            .orElseThrow(() -> new Exception("Doctor not found with id: " + doctorId));
        
        // Update all related patients to have NO_APPOINTMENT status and remove doctor reference
        List<Patient> patients = patientRepo.findAll();
        for (Patient patient : patients) {
            if (patient.getDoctor() != null && patient.getDoctor().getId() == doctorId) {
                patient.setDoctor(null);
                patient.setAppointmentStatus(AppointmentStatus.NO_APPOINTMENT);
                patientRepo.save(patient);
            }
        }
        
        // Delete the doctor
        doctorRepo.delete(doctor);
        
        return "Doctor with ID " + doctorId + " deleted successfully. All related patients have been updated.";
    }
    
    public String deleteDoctorByName(String doctorName) throws Exception {
        Doctor doctor = doctorRepo.findByName(doctorName);
        
        if (doctor == null) {
            throw new Exception("Doctor not found with name: " + doctorName);
        }
        
        // Update all related patients to have NO_APPOINTMENT status and remove doctor reference
        List<Patient> patients = patientRepo.findAll();
        for (Patient patient : patients) {
            if (patient.getDoctor() != null && patient.getDoctor().getId() == doctor.getId()) {
                patient.setDoctor(null);
                patient.setAppointmentStatus(AppointmentStatus.NO_APPOINTMENT);
                patientRepo.save(patient);
            }
        }
        
        // Delete the doctor
        doctorRepo.delete(doctor);
        
        return "Doctor with name '" + doctorName + "' deleted successfully. All related patients have been updated.";
    }
}