package org.northernarc.weeklyassignment3.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "wk3_insurance_plan")
public class InsurancePlan {

    @Id
    @GeneratedValue
    private int planId;

    private String planName;

    private double premium;

    @ManyToMany(mappedBy = "insurancePlans")
    private List<Customer> customers;

    public InsurancePlan(){

    }

    public InsurancePlan(String planName, double premium, List<Customer> customers) {
        this.planName = planName;
        this.premium = premium;
        this.customers = customers;
    }

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public double getPremium() {
        return premium;
    }

    public void setPremium(double premium) {
        this.premium = premium;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }
}