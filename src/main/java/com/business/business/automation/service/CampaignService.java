
package com.business.business.automation.service;

import java.util.List;

import com.business.business.automation.entity.Campaign;
import com.business.business.automation.dto.CampaignRequest;

public interface CampaignService {

    Campaign createCampaign(CampaignRequest request);

    List<Campaign> getAllCampaigns();

    Campaign getCampaignById(Long id);

    List<Campaign> getCampaignsByProductId(Long productId);

    Campaign updateCampaign(Long id, CampaignRequest request);

    Campaign updateCampaignStatus(Long id, String status);

    void deleteCampaign(Long id);
}
