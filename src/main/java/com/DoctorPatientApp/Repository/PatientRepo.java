package com.DoctorPatientApp.Repository;

import com.DoctorPatientApp.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepo extends JpaRepository<Patient,Integer> {
    Patient findByName(String name);
}
