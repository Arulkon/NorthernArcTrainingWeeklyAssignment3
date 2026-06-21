package org.northernarc.weeklyassignment3.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "wk3_customer")
public class Customer {

    @Id
    @GeneratedValue()
    private int customerId;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private String phone;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private KYCDetails kycDetails;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<CreditCard> creditCards;

    @ManyToMany
    @JoinTable(
            name = "wk3_customer_insurance",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "plan_id")
    )
    private List<InsurancePlan> insurancePlans;

    // Constructors
    public Customer() {
    }

    public Customer(String customerName, String phone) {
        this.customerName = customerName;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public KYCDetails getKycDetails() {
        return kycDetails;
    }

    public void setKycDetails(KYCDetails kycDetails) {
        this.kycDetails = kycDetails;
    }

    public List<CreditCard> getCreditCards() {
        return creditCards;
    }

    public void setCreditCards(List<CreditCard> creditCards) {
        this.creditCards = creditCards;
    }

    public List<InsurancePlan> getInsurancePlans() {
        return insurancePlans;
    }

    public void setInsurancePlans(List<InsurancePlan> insurancePlans) {
        this.insurancePlans = insurancePlans;
    }
}