package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.Customer;
import org.northernarc.weeklyassignment3.model.KYCDetails;
import org.northernarc.weeklyassignment3.repository.CustomerRepository;
import org.northernarc.weeklyassignment3.repository.KYCDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class KYCDetailsServiceImplementor implements KYCDetailsService {

    @Autowired
    private KYCDetailsRepository kycDetailsRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public KYCDetails addKYC(int customerId, KYCDetails kyc) {

        Optional<Customer> customer = customerRepository.findById(customerId);

        if (customer.isPresent()) {
            kyc.setCustomer(customer.get());
            return kycDetailsRepository.save(kyc);
        } else {
            System.out.println("Customer not found");
            return null;
        }
    }

    @Override
    public KYCDetails getKYCByCustomerId(int customerId) {

        Optional<KYCDetails> kyc = kycDetailsRepository.findAll()
                .stream()
                .filter(k -> k.getCustomer() != null &&
                        k.getCustomer().getCustomerId() == customerId)
                .findFirst();

        if (kyc.isPresent()) {
            return kyc.get();
        } else {
            System.out.println("KYC not found");
            return null;
        }
    }
}