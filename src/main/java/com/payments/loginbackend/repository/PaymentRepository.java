package com.payments.loginbackend.repository;

import com.payments.loginbackend.model.Patient;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Patient, Long> {
}

