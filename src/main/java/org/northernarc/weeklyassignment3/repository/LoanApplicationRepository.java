package org.northernarc.weeklyassignment3.repository;

import org.northernarc.weeklyassignment3.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, String> {
}
