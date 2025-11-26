package com.hospital.controller;

import com.hospital.dto.BillDTO;
import com.hospital.service.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @GetMapping
    public ResponseEntity<List<BillDTO>> getAllBills() {
        return ResponseEntity.ok(billingService.getAllBills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillDTO> getBillById(@PathVariable String id) {
        return ResponseEntity.ok(billingService.getBillById(id));
    }

    @PostMapping
    public ResponseEntity<BillDTO> createBill(@Valid @RequestBody BillDTO billDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(billingService.createBill(billDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BillDTO> updateBill(
            @PathVariable String id,
            @Valid @RequestBody BillDTO billDTO) {
        return ResponseEntity.ok(billingService.updateBill(id, billDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable String id) {
        billingService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }
}

