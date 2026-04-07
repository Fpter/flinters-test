package org.example;

import org.example.manager.CampaignManager;

public class Main {
    public static void main(String[] args) {
        if (args.length < 4 || !args[0].equals("--input") || !args[2].equals("--output")) {
            System.out.println("Usage: java -cp target/classes org.example.Main --input <input_file> --output <output_dir>");
            System.exit(1);
        }
        String inputPath = args[1];
        String outputDir = args[3];

        CampaignManager campaignManager = new CampaignManager();
        long start = System.currentTimeMillis();

        campaignManager.processCampaigns(inputPath, outputDir + "/top10_ctr.csv", outputDir + "/top10_cpa.csv");

        long end = System.currentTimeMillis();

        System.out.println("Process duration: " + (end - start) + " ms");
    }
}
