package org.northernarc.weeklyassignment3.controller;

import org.northernarc.weeklyassignment3.model.CreditCard;
import org.northernarc.weeklyassignment3.service.CreditCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CreditCardController {

    @Autowired
    private CreditCardService creditCardService;

    @PostMapping("/{customerId}")
    public CreditCard issueCard(@PathVariable int customerId,
                                @RequestBody CreditCard card) {
        return creditCardService.issueCard(customerId, card);
    }

    @GetMapping("/{customerId}")
    public List<CreditCard> getCards(@PathVariable int customerId) {
        return creditCardService.getCardsByCustomer(customerId);
    }
}
