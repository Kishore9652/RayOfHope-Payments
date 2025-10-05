package com.payments.loginbackend.controller;


import com.payments.loginbackend.dto.BalancePaymentRequest;
import com.payments.loginbackend.model.BalancePayment;
import com.payments.loginbackend.model.Patient;
import com.payments.loginbackend.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://127.0.0.1:5500")  // adjust this for your frontend origin if needed
public class PatientController {

    @Autowired
    private PaymentService paymentService;

    // Get all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return paymentService.getAllPatients();
    }

    // Get patient by id
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Patient patient = paymentService.getPatientById(id);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patient);
    }

    // Add new patient
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return paymentService.savePatient(patient);
    }

    // Update patient - mainly for editing balance or other fields
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient updatedPatient) {
        Patient existingPatient = paymentService.getPatientById(id);
        if (existingPatient == null) {
            return ResponseEntity.notFound().build();
        }

        // Update fields - here, you can add fields you want editable
        existingPatient.setName(updatedPatient.getName());
        existingPatient.setAccommodation(updatedPatient.getAccommodation());
        existingPatient.setAdmitDate(updatedPatient.getAdmitDate());
        existingPatient.setEmergencyContact(updatedPatient.getEmergencyContact());
        
        // Important: Do NOT update totalAmount here, only editable fields including balance
        existingPatient.setBalance(updatedPatient.getBalance());

        // Save updated patient
        Patient savedPatient = paymentService.savePatient(existingPatient);
        return ResponseEntity.ok(savedPatient);
    }

    // Delete patient by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        Patient existingPatient = paymentService.getPatientById(id);
        if (existingPatient == null) {
            return ResponseEntity.notFound().build();
        }
        paymentService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
 // Add this inside PatientController.java

    @PutMapping("/{id}/balance-payment")
    public ResponseEntity<Patient> updateBalancePayment(
            @PathVariable Long id,
            @RequestBody BalancePaymentRequest request) {

        Patient patient = paymentService.getPatientById(id);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        double amount = request.getAmount();
        if (amount <= 0 || amount > patient.getBalance()) {
            return ResponseEntity.badRequest().body(null); // Invalid amount
        }

        // ✅ Create and attach BalancePayment
        BalancePayment bp = new BalancePayment();
        bp.setAmount(amount);
        bp.setPaymentDate(request.getPaymentDate());
        bp.setPaymentMode(request.getPaymentMode());
        bp.setPatient(patient);

        // Add to list
        if (patient.getBalancePayments() == null) {
            patient.setBalancePayments(new ArrayList<>());
        }
        patient.getBalancePayments().add(bp);

        // Update totals
        patient.setTotalAmount(patient.getTotalAmount() + amount);
        patient.setBalance(patient.getBalance() - amount);

        Patient updated = paymentService.savePatient(patient);
        return ResponseEntity.ok(updated);
    }
 
    
    @DeleteMapping("/{id}/balance-payment/{balancePaymentId}")
    public ResponseEntity<Void> deleteBalancePayment(
            @PathVariable Long id,
            @PathVariable Long balancePaymentId) {

        Patient patient = paymentService.getPatientById(id);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        boolean deleted = paymentService.deleteBalancePayment(id, balancePaymentId);

        if (!deleted) {
            return ResponseEntity.status(500).build(); // Could not delete
        }

        return ResponseEntity.noContent().build();
    }




}

