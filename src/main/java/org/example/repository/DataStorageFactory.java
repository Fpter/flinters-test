package org.example.repository;

import org.example.entity.CampaignStat;

public class DataStorageFactory {
    public static DataStorage<String, CampaignStat> createCsvDataStorage() {
        return new DataStorageImpl();
    }

    // Future: add createJsonDataStorage(), createDatabaseDataStorage(), etc.
}