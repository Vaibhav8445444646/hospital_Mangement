package com.DoctorPatientApp.Service;

import com.DoctorPatientApp.Model.Patient;
import com.DoctorPatientApp.Repository.PatientRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private PatientRepo patientRepo;

    public PatientService(PatientRepo patientRepo){
        this.patientRepo=patientRepo;
    }
    public Patient create(Patient patient){
        return patientRepo.save(patient);
    }
    public List<Patient> getPatients(){
        return patientRepo.findAll();
    }

}
