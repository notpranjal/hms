package com.hospital.service;

import com.hospital.dto.DashboardStatsDTO;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.BillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillRepository billRepository;

    public DashboardStatsDTO getStats() {
        long totalPatients = patientRepository.count();
        long totalDoctors = doctorRepository.count();
        long totalAppointments = appointmentRepository.count();
        
        double totalRevenue = billRepository.findAll().stream()
                .filter(bill -> bill.getPaymentStatus() == com.hospital.model.Bill.PaymentStatus.PAID)
                .mapToDouble(bill -> bill.getAmount() != null ? bill.getAmount() : 0.0)
                .sum();

        return DashboardStatsDTO.builder()
                .totalPatients(totalPatients)
                .totalDoctors(totalDoctors)
                .totalAppointments(totalAppointments)
                .totalRevenue(totalRevenue)
                .build();
    }
}

