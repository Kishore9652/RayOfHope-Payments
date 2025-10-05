package com.payments.loginbackend.controller;
import java.util.ArrayList;

import com.payments.loginbackend.model.Installment;
import com.payments.loginbackend.model.Patient;
import com.payments.loginbackend.repository.InstallmentRepository;
import com.payments.loginbackend.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/installments")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class InstallmentController {

    @Autowired
    private InstallmentRepository installmentRepository;

    @Autowired
    private PaymentService paymentService;

    
    @PostMapping("/patient/{patientId}")
    public ResponseEntity<Installment> addInstallmentToPatient(
            @PathVariable Long patientId,
            @RequestBody Installment installment) {

        Patient patient = paymentService.getPatientById(patientId);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        installment.setPatient(patient);

        Installment savedInstallment = installmentRepository.save(installment);

        List<Installment> installments = patient.getInstallments();
        if (installments == null) {
            installments = new ArrayList<>();  // Initialize if null
        }
        installments.add(savedInstallment);
        patient.setInstallments(installments);

        double total = installments.stream().mapToDouble(Installment::getAmountPaid).sum();
        patient.setTotalAmount(total);

        // Update balance here if your logic requires it; e.g., deduct installment amount
        // Assuming you want to reduce balance by installment amount:
       // patient.setBalance(patient.getBalance() - savedInstallment.getAmountPaid());

        paymentService.savePatient(patient);

        return ResponseEntity.ok(savedInstallment);
    }


    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Installment>> getInstallmentsByPatient(@PathVariable Long patientId) {
        Patient patient = paymentService.getPatientById(patientId);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        List<Installment> installments = patient.getInstallments();
        return ResponseEntity.ok(installments);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstallment(@PathVariable Long id) {
        Installment installment = installmentRepository.findById(id).orElse(null);
        if (installment == null) {
            return ResponseEntity.notFound().build();
        }

        Patient patient = installment.getPatient();

        // Delete the installment
        installmentRepository.delete(installment);

        // Recalculate totalAmount after deletion
        List<Installment> installments = patient.getInstallments();
        installments.removeIf(inst -> inst.getId().equals(id)); // remove the deleted installment

        double total = installments.stream().mapToDouble(Installment::getAmountPaid).sum();
        patient.setTotalAmount(total);

        // Save updated patient
        paymentService.savePatient(patient);

        return ResponseEntity.noContent().build();
    }

}
