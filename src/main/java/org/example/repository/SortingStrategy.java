package org.example.repository;

import org.example.entity.CampaignStat;

import java.util.Comparator;

public interface SortingStrategy {
    Comparator<CampaignStat> getComparator();
}

class CtrSortingStrategy implements SortingStrategy {
    @Override
    public Comparator<CampaignStat> getComparator() {
        return Comparator.comparingDouble(CampaignStat::getCtr).reversed();
    }
}

class CpaSortingStrategy implements SortingStrategy {
    @Override
    public Comparator<CampaignStat> getComparator() {
        return Comparator.comparingDouble(CampaignStat::getCpa);
    }
}
