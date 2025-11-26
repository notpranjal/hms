package com.hospital.dto;

import com.hospital.model.Appointment;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {
    private String id;
    
    @NotBlank(message = "Patient ID is required")
    private String patientId;
    
    @NotBlank(message = "Doctor ID is required")
    private String doctorId;
    
    private String patientName; // For display purposes
    
    private String doctorName; // For display purposes
    
    private LocalDate appointmentDate;
    
    private LocalTime appointmentTime;
    
    private String reason;
    
    private Appointment.AppointmentStatus status;
}

