package com.DoctorPatientApp.Service;

import com.DoctorPatientApp.Model.AppointmentStatus;
import com.DoctorPatientApp.Model.Doctor;
import com.DoctorPatientApp.Model.Patient;
import com.DoctorPatientApp.Repository.DoctorRepo;
import com.DoctorPatientApp.Repository.PatientRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private PatientRepo patientRepo;
    private DoctorRepo doctorRepo;

    public PatientService(PatientRepo patientRepo, DoctorRepo doctorRepo){
        this.patientRepo=patientRepo;
        this.doctorRepo=doctorRepo;
    }
    public Patient create(Patient patient) throws Exception {
        if( patient.getName()!=null && patient.getName().length()>5) {
            return patientRepo.save(patient);
        }
        throw new Exception("Patient name not valid ");
    }
    public List<Patient> getPatients(){
        return patientRepo.findAll();
    }
    
    public Patient requestAppointment(int patientId, int doctorId) throws Exception {
        Patient patient = patientRepo.findById(patientId)
            .orElseThrow(() -> new Exception("Patient not found with id: " + patientId));
        
        Doctor doctor = doctorRepo.findById(doctorId)
            .orElseThrow(() -> new Exception("Doctor not found with id: " + doctorId));
        
        if (patient.getAppointmentStatus() != AppointmentStatus.NO_APPOINTMENT) {
            throw new Exception("Patient already has an appointment request or appointment");
        }
        
        patient.setDoctor(doctor);
        patient.setAppointmentStatus(AppointmentStatus.PENDING);
        
        return patientRepo.save(patient);
    }
    
    public String deletePatientById(int patientId) throws Exception {
        Patient patient = patientRepo.findById(patientId)
            .orElseThrow(() -> new Exception("Patient not found with id: " + patientId));
        
        patientRepo.delete(patient);
        return "Patient with ID " + patientId + " deleted successfully";
    }
    
    public String deletePatientByName(String patientName) throws Exception {
        Patient patient = patientRepo.findByName(patientName);
        
        if (patient == null) {
            throw new Exception("Patient not found with name: " + patientName);
        }
        
        patientRepo.delete(patient);
        return "Patient with name '" + patientName + "' deleted successfully";
    }

}
