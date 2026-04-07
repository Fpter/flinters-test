package org.example.entity;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CampaignStat {
    private String campaignId;
    private long impressions;
    private long clicks;
    private double spend;
    private long conversions;

    public CampaignStat(String campaignId) {
        this.campaignId = campaignId;
    }

    public void add(long impressions, long clicks, double spend, long conversions) {
        this.impressions += impressions;
        this.clicks += clicks;
        this.spend += spend;
        this.conversions += conversions;
    }

    public double getCtr() {
        if (this.impressions == 0) {
            return 0.0;
        }
        return (double) this.clicks / this.impressions;
    }

    public double getCpa() {
        if (this.conversions == 0) {
            return 0.0;
        }
        return this.spend / this.conversions;
    }

    @Override
    public String toString() {
        return campaignId + "," + impressions + "," + clicks + "," + spend + "," + conversions + "," + getCtr() + "," + getCpa();
    }
}
