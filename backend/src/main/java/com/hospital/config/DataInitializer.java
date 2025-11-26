package com.hospital.config;

import com.hospital.model.Appointment;
import com.hospital.model.Bill;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.BillRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillRepository billRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Only seed minimal data if collections are empty
        if (userRepository.count() == 0) {
            User admin = User.builder()
                    .email("admin@hospital.com")
                    .password(passwordEncoder.encode("Admin@123"))
                    .name("System Admin")
                    .role(User.Role.ADMIN)
                    .build();
            userRepository.save(admin);

            User docUser = User.builder()
                    .email("dr.house@hospital.com")
                    .password(passwordEncoder.encode("Doctor@123"))
                    .name("Dr. Gregory House")
                    .role(User.Role.DOCTOR)
                    .build();
            userRepository.save(docUser);

            User patUser = User.builder()
                    .email("john.doe@patient.com")
                    .password(passwordEncoder.encode("Patient@123"))
                    .name("John Doe")
                    .role(User.Role.PATIENT)
                    .build();
            userRepository.save(patUser);

            Doctor doctor = Doctor.builder()
                    .name("Dr. Gregory House")
                    .email("dr.house@hospital.com")
                    .phone("+1-555-2000")
                    .specialization("Diagnostics")
                    .qualification("MD, Nephrology")
                    .experience(15)
                    .userId(docUser.getId())
                    .build();
            doctorRepository.save(doctor);

            Patient patient = Patient.builder()
                    .name("John Doe")
                    .email("john.doe@patient.com")
                    .phone("+1-555-1000")
                    .dateOfBirth(LocalDate.of(1990, 5, 14))
                    .address("123 Main St, Springfield")
                    .gender("Male")
                    .userId(patUser.getId())
                    .build();
            patientRepository.save(patient);

            Appointment appt = Appointment.builder()
                    .patientId(patient.getId())
                    .doctorId(doctor.getId())
                    .appointmentDate(LocalDate.now().plusDays(1))
                    .appointmentTime(LocalTime.of(10, 30))
                    .reason("Routine checkup")
                    .status(Appointment.AppointmentStatus.SCHEDULED)
                    .build();
            appointmentRepository.save(appt);

            Bill bill = Bill.builder()
                    .patientId(patient.getId())
                    .amount(150.0)
                    .services(List.of("Consultation", "Blood Test"))
                    .billDate(LocalDate.now())
                    .paymentStatus(Bill.PaymentStatus.PAID)
                    .build();
            billRepository.save(bill);
        }
    }
}





