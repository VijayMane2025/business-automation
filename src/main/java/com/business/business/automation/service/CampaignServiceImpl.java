
package com.business.business.automation.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.CampaignRequest;
import com.business.business.automation.entity.Campaign;
import com.business.business.automation.repository.CampaignRepository;

@Service
public class CampaignServiceImpl implements CampaignService  {

    private final CampaignRepository campaignRepository;

    public CampaignServiceImpl(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    @Override
    public Campaign createCampaign(CampaignRequest request) {

        validateRequest(request);

        Campaign campaign = new Campaign();

        campaign.setProductId(request.getProductId());
        campaign.setCampaignName(request.getCampaignName());
        campaign.setAnnouncementText(request.getAnnouncementText());
        campaign.setStartDate(request.getStartDate());
        campaign.setEndDate(request.getEndDate());

        campaign.setStatus(
                request.getStatus() == null
                        ? "ACTIVE"
                        : request.getStatus()
        );

        return campaignRepository.save(campaign);
    }

    @Override
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    @Override
    public Campaign getCampaignById(Long id) {

        return campaignRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Campaign not found with ID: " + id
                ));
    }

    @Override
    public List<Campaign> getCampaignsByProductId(Long productId) {
        return campaignRepository.findByProductId(productId);
    }

    @Override
    public Campaign updateCampaign(Long id, CampaignRequest request) {

        validateRequest(request);

        Campaign campaign = getCampaignById(id);

        campaign.setProductId(request.getProductId());
        campaign.setCampaignName(request.getCampaignName());
        campaign.setAnnouncementText(request.getAnnouncementText());
        campaign.setStartDate(request.getStartDate());
        campaign.setEndDate(request.getEndDate());

        if (request.getStatus() != null) {
            campaign.setStatus(request.getStatus());
        }

        return campaignRepository.save(campaign);
    }

    @Override
    public Campaign updateCampaignStatus(Long id, String status) {

        Campaign campaign = getCampaignById(id);

        if (!List.of("ACTIVE", "INACTIVE", "COMPLETED", "CANCELLED")
                .contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid campaign status"
            );
        }

        campaign.setStatus(status);

        return campaignRepository.save(campaign);
    }

    @Override
    public void deleteCampaign(Long id) {

        Campaign campaign = getCampaignById(id);

        campaignRepository.delete(campaign);
    }

    private void validateRequest(CampaignRequest request) {

        if (request.getProductId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product ID is required"
            );
        }

        if (request.getStartDate() != null
                && request.getEndDate() != null
                && request.getEndDate().isBefore(request.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date cannot be before start date"
            );
        }
    }
}
