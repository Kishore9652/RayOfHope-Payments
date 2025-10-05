package com.payments.loginbackend.model;

import jakarta.persistence.*;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "balance_payments")
public class BalancePayment implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    // Store as String since your client enters date as "12-Jan-2025"
    private String paymentDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    @JsonBackReference
    private Patient patient;

    // Constructors
    public BalancePayment() {}

    public BalancePayment(double amount, String paymentDate, Patient patient) {
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.patient = patient;
    }
    
    private String paymentMode;
//
 // getters and setters
 public String getPaymentMode() {
     return paymentMode;
 }
//
// public void setPaymentMode(String paymentMode) {
//     this.paymentMode = paymentMode;
// }


    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

	public void setPaymentMode(String paymentMode) {
		
		this.paymentMode = paymentMode;
		
	}

	
}
