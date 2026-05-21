package main.java.system;

import java.util.ArrayList;
import java.util.List;
import main.java.assets.FarmAsset;

public class FarmManager {
    private final List<FarmAsset> assets;

    public FarmManager() {
        this.assets = new ArrayList<>();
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
