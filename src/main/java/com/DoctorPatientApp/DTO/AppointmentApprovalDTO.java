package com.DoctorPatientApp.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppointmentApprovalDTO {
    private int doctorId;
    private int patientId;
}
