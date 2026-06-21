package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.Customer;
import org.northernarc.weeklyassignment3.model.InsurancePlan;

public interface InsurancePlanService {
    Customer addCustomer(Customer customer);
    InsurancePlan addPlan(InsurancePlan plan);
    Customer assignPlanToCustomer(int customerId, int planId);
}