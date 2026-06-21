package org.northernarc.weeklyassignment3.repository;

import org.northernarc.weeklyassignment3.model.KYCDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service

@Repository
public interface KYCDetailsRepository extends JpaRepository<KYCDetails, Integer> {
}
