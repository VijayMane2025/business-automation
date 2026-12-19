
package com.business.business.automation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.business.business.automation.dto.CampaignRequest;
import com.business.business.automation.dto.CampaignStatusRequest;
import com.business.business.automation.entity.Campaign;
import com.business.business.automation.service.CampaignService;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    // 1. Create Campaign
    @PostMapping
    public ResponseEntity<Campaign> createCampaign(
            @RequestBody CampaignRequest request) {

        Campaign campaign = campaignService.createCampaign(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(campaign);
    }

    // 2. Get All Campaigns
    @GetMapping
    public ResponseEntity<List<Campaign>> getAllCampaigns() {

        return ResponseEntity.ok(campaignService.getAllCampaigns());
    }

    // 3. Get Campaign By ID
    @GetMapping("/{id}")
    public ResponseEntity<Campaign> getCampaignById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                campaignService.getCampaignById(id));
    }

    // 4. Get Campaigns By Product ID
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Campaign>> getCampaignsByProductId(
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                campaignService.getCampaignsByProductId(productId));
    }

    // 5. Update Campaign
    @PutMapping("/{id}")
    public ResponseEntity<Campaign> updateCampaign(
            @PathVariable Long id,
            @RequestBody CampaignRequest request) {

        return ResponseEntity.ok(
                campaignService.updateCampaign(id, request));
    }

    // 6. Update Campaign Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Campaign> updateCampaignStatus(
            @PathVariable Long id,
            @RequestBody CampaignStatusRequest request) {

        return ResponseEntity.ok(
                campaignService.updateCampaignStatus(
                        id, request.getStatus()));
    }

    // 7. Delete Campaign
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCampaign(
            @PathVariable Long id) {

        campaignService.deleteCampaign(id);

        return ResponseEntity.ok("Campaign deleted successfully");
    }
}
