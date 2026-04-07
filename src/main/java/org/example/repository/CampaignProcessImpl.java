package org.example.repository;

import org.example.entity.CampaignStat;

import java.util.*;

public class CampaignProcessImpl implements CampaignProcess {
    private final SortingStrategy ctrStrategy = new CtrSortingStrategy();
    private final SortingStrategy cpaStrategy = new CpaSortingStrategy();

    @Override
    public List<CampaignStat> getTopHighestByCtr(Map<String, CampaignStat> campaignStatMap, int top) {
        return topNByComparator(campaignStatMap.values(), ctrStrategy.getComparator(), top);
    }

    @Override
    public List<CampaignStat> getTopLowestByCpa(Map<String, CampaignStat> campaignStatMap, int top) {
        List<CampaignStat> statsWithConversion = new ArrayList<>();
        for (CampaignStat stat : campaignStatMap.values()) {
            if (stat.getConversions() > 0) {
                statsWithConversion.add(stat);
            }
        }
        return topNByComparator(statsWithConversion, cpaStrategy.getComparator(), top);
    }

    private List<CampaignStat> topNByComparator(Collection<CampaignStat> stats,
                                                Comparator<CampaignStat> targetOrder,
                                                int top) {
        if (top <= 0 || stats.isEmpty()) {
            return Collections.emptyList();
        }

        PriorityQueue<CampaignStat> heap = new PriorityQueue<>(targetOrder.reversed());
        for (CampaignStat stat : stats) {
            if (heap.size() < top) {
                heap.offer(stat);
                continue;
            }

            CampaignStat worstCurrent = heap.peek();
            if (worstCurrent != null && targetOrder.compare(stat, worstCurrent) < 0) {
                heap.poll();
                heap.offer(stat);
            }
        }

        List<CampaignStat> result = new ArrayList<>(heap);
        result.sort(targetOrder);
        return result;
    }
}
