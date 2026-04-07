package org.example.manager;

import org.example.entity.CampaignStat;
import org.example.repository.CampaignProcess;
import org.example.repository.CampaignProcessImpl;
import org.example.repository.DataStorage;
import org.example.repository.DataStorageFactory;

import java.util.List;
import java.util.Map;

public class CampaignManager {
    private Map<String, CampaignStat> campaignStatMap;
    private final CampaignProcess campaignProcess;
    private final DataStorage<String, CampaignStat> dataStorage;

    public CampaignManager() {
        this.campaignProcess = new CampaignProcessImpl();
        this.dataStorage = DataStorageFactory.createCsvDataStorage();
    }

    public void processCampaigns(String inputPath, String ctrOutputPath, String cpaOutputPath) {
        readData(inputPath);
        getTopHighestByCtr(ctrOutputPath);
        getTopLowestByCpa(cpaOutputPath);
    }

    private void readData(String inputPath) {
        campaignStatMap = dataStorage.readData(inputPath);
    }

    private void getTopHighestByCtr(String outputPath) {
        List<CampaignStat> campaignStatList = campaignProcess.getTopHighestByCtr(campaignStatMap, 10);
        dataStorage.writeData(outputPath, campaignStatList);
    }

    private void getTopLowestByCpa(String outputPath) {
        List<CampaignStat> campaignStatList = campaignProcess.getTopLowestByCpa(campaignStatMap, 10);
        dataStorage.writeData(outputPath, campaignStatList);
    }

}
