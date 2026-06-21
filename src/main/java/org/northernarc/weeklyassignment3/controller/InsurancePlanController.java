package org.northernarc.weeklyassignment3.controller;

import org.northernarc.weeklyassignment3.model.Customer;
import org.northernarc.weeklyassignment3.model.InsurancePlan;
import org.northernarc.weeklyassignment3.service.InsurancePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insurance")
public class InsurancePlanController {


    @Autowired
    private InsurancePlanService insurancePlanService;

    @PostMapping("/customer")
    public Customer addCustomer(@RequestBody Customer customer) {
        return insurancePlanService.addCustomer(customer);
    }

    @PostMapping("/plan")
    public InsurancePlan addPlan(@RequestBody InsurancePlan plan) {
        return insurancePlanService.addPlan(plan);
    }

    @PostMapping("/{customerId}/assign/{planId}")
    public Customer assignPlan(@PathVariable int customerId,
                               @PathVariable int planId) {
        return insurancePlanService.assignPlanToCustomer(customerId, planId);
    }
}