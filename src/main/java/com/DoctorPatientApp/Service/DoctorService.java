package com.DoctorPatientApp.Service;

import com.DoctorPatientApp.Model.Doctor;
import com.DoctorPatientApp.Repository.DoctorRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepo doctorRepo;
    public DoctorService(DoctorRepo doctorRepo){
        this.doctorRepo=doctorRepo;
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
}