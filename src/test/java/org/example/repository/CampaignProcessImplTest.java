package org.example.repository;

import org.example.entity.CampaignStat;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CampaignProcessImplTest {

    @Test
    void testGetTopHighestByCtr() {
        CampaignProcessImpl process = new CampaignProcessImpl();
        Map<String, CampaignStat> map = new HashMap<>();

        CampaignStat stat1 = CampaignStat.builder()
                .campaignId("CMP001")
                .impressions(1000)
                .clicks(50)
                .spend(100.0)
                .conversions(5)
                .build();

        CampaignStat stat2 = CampaignStat.builder()
                .campaignId("CMP002")
                .impressions(1000)
                .clicks(100)
                .spend(100.0)
                .conversions(5)
                .build();

        map.put("CMP001", stat1);
        map.put("CMP002", stat2);

        List<CampaignStat> result = process.getTopHighestByCtr(map, 2);

        assertEquals(2, result.size());
        assertEquals("CMP002", result.get(0).getCampaignId()); // Higher CTR
        assertEquals("CMP001", result.get(1).getCampaignId());
    }

    @Test
    void testGetTopLowestByCpa() {
        CampaignProcessImpl process = new CampaignProcessImpl();
        Map<String, CampaignStat> map = new HashMap<>();

        CampaignStat stat1 = CampaignStat.builder()
                .campaignId("CMP001")
                .impressions(1000)
                .clicks(50)
                .spend(100.0)
                .conversions(5)
                .build();

        CampaignStat stat2 = CampaignStat.builder()
                .campaignId("CMP002")
                .impressions(1000)
                .clicks(50)
                .spend(50.0)
                .conversions(5)
                .build();

        CampaignStat stat3 = CampaignStat.builder()
                .campaignId("CMP003")
                .impressions(1000)
                .clicks(50)
                .spend(100.0)
                .conversions(0) // Should be excluded
                .build();

        map.put("CMP001", stat1);
        map.put("CMP002", stat2);
        map.put("CMP003", stat3);

        List<CampaignStat> result = process.getTopLowestByCpa(map, 2);

        assertEquals(2, result.size());
        assertEquals("CMP002", result.get(0).getCampaignId()); // Lower CPA
        assertEquals("CMP001", result.get(1).getCampaignId());
    }

    @Test
    void testGetTopWithZeroLimit() {
        CampaignProcessImpl process = new CampaignProcessImpl();
        Map<String, CampaignStat> map = new HashMap<>();
        map.put("CMP001", CampaignStat.builder()
                .campaignId("CMP001")
                .impressions(1000)
                .clicks(10)
                .spend(100.0)
                .conversions(1)
                .build());

        assertTrue(process.getTopHighestByCtr(map, 0).isEmpty());
        assertTrue(process.getTopLowestByCpa(map, 0).isEmpty());
    }

    @Test
    void testGetTopHighestByCtrWhenTopSmallerThanDataset() {
        CampaignProcessImpl process = new CampaignProcessImpl();
        Map<String, CampaignStat> map = new HashMap<>();

        map.put("CMP001", CampaignStat.builder().campaignId("CMP001").impressions(1000).clicks(10).spend(50.0).conversions(1).build());  // 0.01
        map.put("CMP002", CampaignStat.builder().campaignId("CMP002").impressions(1000).clicks(30).spend(50.0).conversions(1).build());  // 0.03
        map.put("CMP003", CampaignStat.builder().campaignId("CMP003").impressions(1000).clicks(20).spend(50.0).conversions(1).build());  // 0.02
        map.put("CMP004", CampaignStat.builder().campaignId("CMP004").impressions(1000).clicks(40).spend(50.0).conversions(1).build());  // 0.04

        List<CampaignStat> result = process.getTopHighestByCtr(map, 2);

        assertEquals(2, result.size());
        assertEquals("CMP004", result.get(0).getCampaignId());
        assertEquals("CMP002", result.get(1).getCampaignId());
    }
}
