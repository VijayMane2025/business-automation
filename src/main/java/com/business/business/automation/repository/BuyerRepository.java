package com.business.business.automation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.business.business.automation.entity.Buyer;

public interface BuyerRepository extends JpaRepository<Buyer, Long> {
}
