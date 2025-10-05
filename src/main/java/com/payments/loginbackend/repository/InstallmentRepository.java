package com.payments.loginbackend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

public interface InstallmentRepository extends JpaRepository<com.payments.loginbackend.model.Installment, Long> {
}

