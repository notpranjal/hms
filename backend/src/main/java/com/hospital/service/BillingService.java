package com.hospital.service;

import com.hospital.dto.BillDTO;
import com.hospital.model.Bill;
import com.hospital.model.Patient;
import com.hospital.repository.BillRepository;
import com.hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillRepository billRepository;
    private final PatientRepository patientRepository;

    public List<BillDTO> getAllBills() {
        return billRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BillDTO getBillById(String id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));
        return convertToDTO(bill);
    }

    public BillDTO createBill(BillDTO billDTO) {
        Patient patient = patientRepository.findById(billDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Bill bill = Bill.builder()
                .patientId(billDTO.getPatientId())
                .amount(billDTO.getAmount())
                .services(billDTO.getServices())
                .billDate(billDTO.getBillDate() != null 
                        ? billDTO.getBillDate() 
                        : java.time.LocalDate.now())
                .paymentStatus(billDTO.getPaymentStatus() != null 
                        ? billDTO.getPaymentStatus() 
                        : Bill.PaymentStatus.PENDING)
                .build();

        Bill saved = billRepository.save(bill);
        return convertToDTO(saved);
    }

    public BillDTO updateBill(String id, BillDTO billDTO) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setAmount(billDTO.getAmount());
        bill.setServices(billDTO.getServices());
        if (billDTO.getPaymentStatus() != null) {
            bill.setPaymentStatus(billDTO.getPaymentStatus());
        }

        Bill updated = billRepository.save(bill);
        return convertToDTO(updated);
    }

    public void deleteBill(String id) {
        if (!billRepository.existsById(id)) {
            throw new RuntimeException("Bill not found");
        }
        billRepository.deleteById(id);
    }

    private BillDTO convertToDTO(Bill bill) {
        String patientName = patientRepository.findById(bill.getPatientId())
                .map(Patient::getName)
                .orElse("Unknown");

        return BillDTO.builder()
                .id(bill.getId())
                .patientId(bill.getPatientId())
                .patientName(patientName)
                .amount(bill.getAmount())
                .services(bill.getServices())
                .billDate(bill.getBillDate())
                .paymentStatus(bill.getPaymentStatus())
                .build();
    }
}

