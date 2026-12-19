package com.business.business.automation.service;

import java.util.List;
import com.business.business.automation.dto.BuyerRequest;
import com.business.business.automation.entity.Buyer;

public interface BuyerService {

    Buyer createBuyer(BuyerRequest request);

    List<Buyer> getAllBuyers();

    Buyer getBuyerById(Long id);

    Buyer updateBuyer(Long id, BuyerRequest request);

    Buyer deactivateBuyer(Long id);

    void deleteBuyer(Long id);
}
