package org.example.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CampaignStatTest {

    @Test
    void testCtrShouldBeZeroWhenImpressionsIsZero() {
        CampaignStat stat = CampaignStat.builder()
                .campaignId("CMP001")
                .impressions(0)
                .clicks(10)
                .spend(100.0)
                .conversions(5)
                .build();

        assertEquals(0.0, stat.getCtr());
    }

    @Test
    void testCpaShouldBeZeroWhenConversionsIsZero() {
        CampaignStat stat = CampaignStat.builder()
                .campaignId("CMP001")
                .impressions(1000)
                .clicks(10)
                .spend(100.0)
                .conversions(0)
                .build();

        assertEquals(0.0, stat.getCpa());
    }
}
