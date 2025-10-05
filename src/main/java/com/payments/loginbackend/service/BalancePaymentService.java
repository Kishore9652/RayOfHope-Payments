package com.payments.loginbackend.service;

import com.payments.loginbackend.model.BalancePayment;
import com.payments.loginbackend.model.Patient;
import com.payments.loginbackend.repository.BalancePaymentRepository;
import com.payments.loginbackend.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BalancePaymentService {

    @Autowired
    private BalancePaymentRepository balancePaymentRepository;

    @Autowired
    private PaymentRepository patientRepository;

    public BalancePayment saveBalancePayment(Long patientId, BalancePayment payment) {
        Patient patient = patientRepository.findById(patientId).orElse(null);
        if (patient == null) {
            throw new RuntimeException("Patient not found with ID: " + patientId);
        }

        payment.setPatient(patient);
        return balancePaymentRepository.save(payment);
    }

    public List<BalancePayment> getPaymentsForPatient(Long patientId) {
        return balancePaymentRepository.findByPatientId(patientId);
    }

    public void deleteBalancePayment(Long id) {
        balancePaymentRepository.deleteById(id);
    }
}
