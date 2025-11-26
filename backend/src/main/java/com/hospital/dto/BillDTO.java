package com.hospital.dto;

import com.hospital.model.Bill;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillDTO {
    private String id;
    
    @NotBlank(message = "Patient ID is required")
    private String patientId;
    
    private String patientName; // For display purposes
    
    @NotNull(message = "Amount is required")
    private Double amount;
    
    private List<String> services;
    
    private LocalDate billDate;
    
    private Bill.PaymentStatus paymentStatus;
}

