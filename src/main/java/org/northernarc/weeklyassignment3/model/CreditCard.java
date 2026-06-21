package org.northernarc.weeklyassignment3.model;


import jakarta.persistence.*;

@Entity
@Table(name = "wk3_credit_card")
public class CreditCard {

    @Id
    @GeneratedValue
    private int cardId;
    private String cardNumber;
    private double creditLimit;
    private String status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public CreditCard(){

    }

    public CreditCard(String cardNumber, double creditLimit, String status, Customer customer) {
        this.cardNumber = cardNumber;
        this.creditLimit = creditLimit;
        this.status = status;
        this.customer = customer;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}