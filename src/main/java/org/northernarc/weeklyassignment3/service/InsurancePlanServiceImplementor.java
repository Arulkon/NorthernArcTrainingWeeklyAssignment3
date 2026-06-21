package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.Customer;
import org.northernarc.weeklyassignment3.model.InsurancePlan;
import org.northernarc.weeklyassignment3.repository.CustomerRepository;
import org.northernarc.weeklyassignment3.repository.InsurancePlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InsurancePlanServiceImplementor implements InsurancePlanService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private InsurancePlanRepository planRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public InsurancePlan addPlan(InsurancePlan plan) {
        return planRepository.save(plan);
    }

    @Override
    public Customer assignPlanToCustomer(int customerId, int planId) {

        Optional<Customer> customerOpt = customerRepository.findById(customerId);
        Optional<InsurancePlan> planOpt = planRepository.findById(planId);

        if (customerOpt.isPresent() && planOpt.isPresent()) {

            Customer customer = customerOpt.get();
            InsurancePlan plan = planOpt.get();

            customer.getInsurancePlans().add(plan);

            return customerRepository.save(customer);

        } else {
            System.out.println("Customer or Plan not found");
            return null;
        }
    }
}