package com.payments.loginbackend.repository;

import com.payments.loginbackend.model.BalancePayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BalancePaymentRepository extends JpaRepository<BalancePayment, Long> {
    List<BalancePayment> findByPatientId(Long patientId);
}
