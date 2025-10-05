package com.payments.loginbackend.controller;

import com.payments.loginbackend.model.BalancePayment;
import com.payments.loginbackend.service.BalancePaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/balance-payments")
@CrossOrigin(origins = "http://127.0.0.1:5500")  // Adjust if needed
public class BalancePaymentController {

    @Autowired
    private BalancePaymentService balancePaymentService;

    @PostMapping("/patient/{patientId}")
    public ResponseEntity<BalancePayment> addPayment(@PathVariable Long patientId, @RequestBody BalancePayment payment) {
        try {
            BalancePayment saved = balancePaymentService.saveBalancePayment(patientId, payment);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<BalancePayment>> getPaymentsForPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(balancePaymentService.getPaymentsForPatient(patientId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        balancePaymentService.deleteBalancePayment(id);
        return ResponseEntity.noContent().build();
    }
}
