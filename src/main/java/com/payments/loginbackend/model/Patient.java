package com.payments.loginbackend.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Patient {

    @Id
    
    private Long id;

    private String name;
    private String accommodation;
    private String admitDate;            
    private String emergencyContact;

    private double totalAmount;          
    private double balance;              

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Installment> installments;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<BalancePayment> balancePayments;

    public List<BalancePayment> getBalancePayments() {
        return balancePayments;
    }

    public void setBalancePayments(List<BalancePayment> balancePayments) {
        this.balancePayments = balancePayments;
        if (balancePayments != null) {
            for (BalancePayment bp : balancePayments) {
                bp.setPatient(this);
            }
        }
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public String getAccommodation() {
        return accommodation;
    }
    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public String getAdmitDate() {
        return admitDate;
    }
    public void setAdmitDate(String admitDate) {
        this.admitDate = admitDate;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }
    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Installment> getInstallments() {
        return installments;
    }
    public void setInstallments(List<Installment> installments) {
        this.installments = installments;
        if(installments != null) {
            for (Installment inst : installments) {
                inst.setPatient(this);
            }
        }
    }
}
