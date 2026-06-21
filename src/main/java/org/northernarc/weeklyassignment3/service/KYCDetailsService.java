package org.northernarc.weeklyassignment3.service;

import org.northernarc.weeklyassignment3.model.KYCDetails;

public interface KYCDetailsService {
    KYCDetails addKYC(int customerId, KYCDetails kyc);
    KYCDetails getKYCByCustomerId(int customerId);
}