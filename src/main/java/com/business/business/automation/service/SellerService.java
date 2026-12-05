package com.business.business.automation.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.business.business.automation.dto.SellerRequest;
import com.business.business.automation.dto.SellerResponse;
import com.business.business.automation.entity.Seller;
import com.business.business.automation.entity.SellerStatus;
import com.business.business.automation.repository.SellerRepository;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @Transactional
    public SellerResponse createSeller(SellerRequest request) {

        Seller seller = new Seller();

        seller.setSellerName(request.getSellerName());
        seller.setPhone(request.getPhone());
        seller.setEmail(request.getEmail());
        seller.setPlatformName(request.getPlatformName());
        seller.setSellerCode(request.getSellerCode());
        seller.setStatus(SellerStatus.ACTIVE);

        Seller savedSeller = sellerRepository.save(seller);

        return convertToResponse(savedSeller);
    }

    @Transactional(readOnly = true)
    public List<SellerResponse> getAllSellers() {

        return sellerRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SellerResponse getSellerById(Long id) {

        Seller seller = findSeller(id);

        return convertToResponse(seller);
    }

    @Transactional
    public SellerResponse updateSeller(
            Long id,
            SellerRequest request) {

        Seller seller = findSeller(id);

        seller.setSellerName(request.getSellerName());
        seller.setPhone(request.getPhone());
        seller.setEmail(request.getEmail());
        seller.setPlatformName(request.getPlatformName());
        seller.setSellerCode(request.getSellerCode());

        Seller updatedSeller = sellerRepository.save(seller);

        return convertToResponse(updatedSeller);
    }

    @Transactional
    public SellerResponse deactivateSeller(Long id) {

        Seller seller = findSeller(id);

        seller.setStatus(SellerStatus.INACTIVE);

        Seller updatedSeller = sellerRepository.save(seller);

        return convertToResponse(updatedSeller);
    }

    private Seller findSeller(Long id) {

        return sellerRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Seller not found with ID: " + id
                        )
                );
    }

    private SellerResponse convertToResponse(Seller seller) {

        return new SellerResponse(
                seller.getId(),
                seller.getSellerName(),
                seller.getPhone(),
                seller.getEmail(),
                seller.getPlatformName(),
                seller.getSellerCode(),
                seller.getStatus(),
                seller.getCreatedAt()
        );
    }
}
