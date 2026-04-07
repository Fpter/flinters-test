package org.example.repository;

import org.example.entity.CampaignStat;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStorageImpl implements DataStorage<String, CampaignStat> {
    @Override
    public Map<String, CampaignStat> readData(String inputPath) {
        Map<String, CampaignStat> campaignStatMap = new HashMap<>();
        Path path = Paths.get(inputPath);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            boolean isFirstLine = true;
            long lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                try {
                    String[] datas = line.split(",");
                    if (datas.length != 6) {
                        System.err.println("Invalid format at line " + lineNumber);
                        continue;
                    }
                    String campaignId = datas[0];
                    long impressions = Long.parseLong(datas[2]);
                    long clicks = Long.parseLong(datas[3]);
                    double spend = Double.parseDouble(datas[4]);
                    long conversions = Long.parseLong(datas[5]);
                    campaignStatMap.computeIfAbsent(campaignId, CampaignStat::new)
                            .add(impressions, clicks, spend, conversions);
                } catch (Exception e) {
                    System.err.println("Error parsing line " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading file", e);
        }
        return campaignStatMap;
    }

    @Override
    public void writeData(String path, List<CampaignStat> campaignStatList) {
        Path filePath = Paths.get(path);
        Path parent = filePath.getParent();

        try {
            if (parent != null) {
                Files.createDirectories(parent);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error creating output directory", e);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {

            writer.write("campaign_id,total_impressions,total_clicks,total_spend,total_conversions,CTR,CPA");
            writer.newLine();

            for (CampaignStat c : campaignStatList) {
                String line = String.format("%s,%d,%d,%.2f,%d,%.4f,%.2f",
                        c.getCampaignId(),
                        c.getImpressions(),
                        c.getClicks(),
                        c.getSpend(),
                        c.getConversions(),
                        c.getCtr(),
                        c.getCpa()
                );

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Error writing file", e);
        }
    }

}
