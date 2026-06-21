package org.northernarc.weeklyassignment3.model;


import jakarta.persistence.*;

@Entity
@Table(name = "wk3_kyc_details")
public class KYCDetails {

    @Id
    @GeneratedValue()
    private int kycId;
    @Column(nullable = false)
    private String aadhaarNo;
    @Column(nullable = false)
    private String panNo;
    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Constructors
    public KYCDetails() {
    }

    public KYCDetails(String aadhaarNo, String panNo) {
        this.aadhaarNo = aadhaarNo;
        this.panNo = panNo;
    }

    // Getters and Setters
    public int getKycId() {
        return kycId;
    }

    public void setKycId(int kycId) {
        this.kycId = kycId;
    }

    public String getAadhaarNo() {
        return aadhaarNo;
    }

    public void setAadhaarNo(String aadhaarNo) {
        this.aadhaarNo = aadhaarNo;
    }

    public String getPanNo() {
        return panNo;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}