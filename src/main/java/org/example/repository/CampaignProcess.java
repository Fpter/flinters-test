package org.example.repository;

import org.example.entity.CampaignStat;

import java.util.List;
import java.util.Map;

public interface CampaignProcess {
    List<CampaignStat> getTopHighestByCtr(Map<String, CampaignStat> campaignStatMap, int top);

    List<CampaignStat> getTopLowestByCpa(Map<String, CampaignStat> campaignStatMap, int top);
}
