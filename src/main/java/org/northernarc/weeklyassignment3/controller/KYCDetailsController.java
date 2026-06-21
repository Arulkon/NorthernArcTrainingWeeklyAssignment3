package org.northernarc.weeklyassignment3.controller;


import org.northernarc.weeklyassignment3.model.KYCDetails;
import org.northernarc.weeklyassignment3.service.KYCDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kyc")
public class KYCDetailsController {

    @Autowired
    private KYCDetailsService kycDetailsService;

    @PostMapping("/{customerId}")
    public KYCDetails addKYC(@PathVariable int customerId,
                             @RequestBody KYCDetails kyc) {
        return kycDetailsService.addKYC(customerId, kyc);
    }

    @GetMapping("/{customerId}")
    public KYCDetails getKYC(@PathVariable int customerId) {
        return kycDetailsService.getKYCByCustomerId(customerId);
    }
}