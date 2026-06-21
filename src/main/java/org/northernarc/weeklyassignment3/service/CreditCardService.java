package org.northernarc.weeklyassignment3.service;

import java.util.List;
import org.northernarc.weeklyassignment3.model.CreditCard;

public interface CreditCardService {
    CreditCard issueCard(int customerId, CreditCard card);
    List<CreditCard> getCardsByCustomer(int customerId);
}