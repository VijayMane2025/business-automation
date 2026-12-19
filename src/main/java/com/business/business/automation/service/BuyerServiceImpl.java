package com.business.business.automation.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.BuyerRequest;
import com.business.business.automation.entity.Buyer;
import com.business.business.automation.repository.BuyerRepository;
import com.business.business.automation.service.BuyerService;

@Service
public class BuyerServiceImpl implements BuyerService {

    private final BuyerRepository buyerRepository;

    public BuyerServiceImpl(BuyerRepository buyerRepository) {
        this.buyerRepository = buyerRepository;
    }

    @Override
    public Buyer createBuyer(BuyerRequest request) {

        Buyer buyer = new Buyer();

        buyer.setUserId(request.getUserId());
        buyer.setBuyerName(request.getBuyerName());
        buyer.setPhone(request.getPhone());
        buyer.setEmail(request.getEmail());
        buyer.setAccountName(request.getAccountName());
        buyer.setWhatsappOptIn(request.getWhatsappOptIn());

        return buyerRepository.save(buyer);
    }

    @Override
    public List<Buyer> getAllBuyers() {
        return buyerRepository.findAll();
    }

    @Override
    public Buyer getBuyerById(Long id) {
        return buyerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Buyer not found with ID: " + id));
    }

    @Override
    public Buyer updateBuyer(Long id, BuyerRequest request) {

        Buyer buyer = getBuyerById(id);

        buyer.setUserId(request.getUserId());
        buyer.setBuyerName(request.getBuyerName());
        buyer.setPhone(request.getPhone());
        buyer.setEmail(request.getEmail());
        buyer.setAccountName(request.getAccountName());
        buyer.setWhatsappOptIn(request.getWhatsappOptIn());

        return buyerRepository.save(buyer);
    }

    @Override
    public Buyer deactivateBuyer(Long id) {

        Buyer buyer = getBuyerById(id);
        buyer.setStatus("INACTIVE");

        return buyerRepository.save(buyer);
    }

    @Override
    public void deleteBuyer(Long id) {
        Buyer buyer = getBuyerById(id);
        buyerRepository.delete(buyer);
    }
}
