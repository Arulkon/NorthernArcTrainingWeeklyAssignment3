package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.CreditCard;
import org.northernarc.weeklyassignment3.model.Customer;
import org.northernarc.weeklyassignment3.repository.CreditCardRepository;
import org.northernarc.weeklyassignment3.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditCardServiceImplementor implements CreditCardService{
    @Autowired
    private CreditCardRepository creditCardRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public CreditCard issueCard(int customerId, CreditCard card) {

        Optional<Customer> customer = customerRepository.findById(customerId);

        if (customer.isPresent()) {

            card.setCustomer(customer.get());
            card.setStatus("ACTIVE");

            return creditCardRepository.save(card);

        } else {
            System.out.println("Customer not found");
            return null;
        }
    }

    @Override
    public List<CreditCard> getCardsByCustomer(int customerId) {

        return creditCardRepository.findAll()
                .stream()
                .filter(c -> c.getCustomer() != null &&
                        c.getCustomer().getCustomerId() == customerId)
                .toList();
    }
}
