package com.business.business.automation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.business.business.automation.entity.Seller;
import com.business.business.automation.entity.SellerStatus;

public interface SellerRepository
        extends JpaRepository<Seller, Long> {

    List<Seller> findByStatus(SellerStatus status);

    boolean existsBySellerCode(String sellerCode);
}
