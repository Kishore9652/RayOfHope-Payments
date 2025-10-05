package com.payments.loginbackend.service;

import com.payments.loginbackend.model.BalancePayment;
import com.payments.loginbackend.model.Patient;
import com.payments.loginbackend.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient savePatient(Patient patient) {
        // Set patient for all installments (if any)
        if (patient.getInstallments() != null && !patient.getInstallments().isEmpty()) {
            for (var inst : patient.getInstallments()) {
                inst.setPatient(patient);
            }
        }

        // ✅ Set patient for all balance payments (if any)
        if (patient.getBalancePayments() != null && !patient.getBalancePayments().isEmpty()) {
            for (var bp : patient.getBalancePayments()) {
                bp.setPatient(patient);
            }
        }

        // ✅ Just save as-is (totalAmount, balance already updated in controller)
        return patientRepository.save(patient);
    }


    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }
    
    public boolean deleteBalancePayment(Long patientId, Long balancePaymentId) {
        Patient patient = getPatientById(patientId);
        if (patient == null || patient.getBalancePayments() == null) {
            return false;
        }

        List<BalancePayment> balancePayments = patient.getBalancePayments();
        boolean removed = balancePayments.removeIf(bp -> bp.getId().equals(balancePaymentId));
        if (removed) {
            savePatient(patient);
        }
        return removed;
    }

}
