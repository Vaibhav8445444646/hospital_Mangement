package com.DoctorPatientApp.Repository;

import com.DoctorPatientApp.Model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepo extends JpaRepository<Doctor,Integer> {
    Doctor findByName(String name);
}
