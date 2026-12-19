
package com.business.business.automation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.business.business.automation.entity.Campaign;

@Repository
public interface CampaignRepository
        extends JpaRepository<Campaign, Long> {

    List<Campaign> findByProductId(Long productId);

    List<Campaign> findByStatus(String status);
}
