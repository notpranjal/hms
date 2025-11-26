package com.hospital.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "bills")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bill {
    @Id
    private String id;
    
    private String patientId;
    private Double amount;
    private List<String> services;
    private LocalDate billDate;
    private PaymentStatus paymentStatus;
    
    public enum PaymentStatus {
        PAID,
        PENDING,
        OVERDUE
    }
}

