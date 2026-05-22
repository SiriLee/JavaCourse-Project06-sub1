package main.java.system;

import java.util.ArrayList;
import java.util.List;
import main.java.assets.FarmAsset;
import main.java.functions.IHarvestable;
import main.java.functions.IMaintainable;

public class FarmManager {
    private final List<FarmAsset> assets;
    private double totalMaintenanceCost;

    public FarmManager() {
        this.assets = new ArrayList<>();
        this.totalMaintenanceCost = 0.0;
    }

    public void addAsset(FarmAsset asset) {
        if (asset != null) {
            assets.add(asset);
        }
    }

    public void printAllAssets() {
        for (FarmAsset asset : assets) {
            String assetInfo = asset.getAssetInfo();
            double currentValue = asset.getCurrentValue();

            String name = extractName(assetInfo);
            double baseCost = extractBaseCost(assetInfo);

            System.out.printf("名称: %s, 基础成本: %.1f, 当前估值: %.1f%n", name, baseCost, currentValue);
        }
    }

    public void dailyProcess() {
        totalMaintenanceCost = 0.0;

        for (FarmAsset asset : assets) {
            String name = extractName(asset.getAssetInfo());

            if (asset instanceof IMaintainable) {
                try {
                    IMaintainable maintainable = (IMaintainable) asset;
                    double maintenanceCost = maintainable.performMaintenance();
                    totalMaintenanceCost += maintenanceCost;
                    System.out.printf("对 %s 进行维护，花费 %.1f 元。%n", name, maintenanceCost);
                } catch (RuntimeException ex) {
                    System.out.printf("对 %s 进行维护失败。%n", name);
                }
            }

            if (asset instanceof IHarvestable) {
                try {
                    IHarvestable harvestable = (IHarvestable) asset;
                    if (harvestable.isHarvestable()) {
                        String harvestResult = harvestable.harvest();
                        if (harvestResult != null) {
                            System.out.printf("从 %s 收获到: %s%n", name, harvestResult);
                        } else {
                            System.out.printf("从 %s 收获失败%n", name);
                        }
                    } else {
                        System.out.printf("%s 今天无法收获。%n", name);
                    }
                } catch (RuntimeException ex) {
                    System.out.printf("从 %s 收获失败%n", name);
                }
            }
        }

        System.out.printf("今日总维护费用: %.1f 元。%n", totalMaintenanceCost);
    }

    private String extractName(String assetInfo) {
        int colonIndex = assetInfo.indexOf(':');
        if (colonIndex > 0) {
            return assetInfo.substring(0, colonIndex).trim();
        }
        return assetInfo;
    }

    private double extractBaseCost(String assetInfo) {
        int dollarIndex = assetInfo.indexOf('$');
        if (dollarIndex < 0) {
            return 0.0;
        }

        int endIndex = dollarIndex + 1;
        while (endIndex < assetInfo.length()) {
            char c = assetInfo.charAt(endIndex);
            if ((c >= '0' && c <= '9') || c == '.') {
                endIndex++;
            } else {
                break;
            }
        }

        String numberPart = assetInfo.substring(dollarIndex + 1, endIndex);
        try {
            return Double.parseDouble(numberPart);
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }
}
