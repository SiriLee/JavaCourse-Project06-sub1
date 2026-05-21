package main.java.assets;

public abstract class FarmAsset {
    protected String name;
    protected double baseCost;

    public FarmAsset(String name, double cost) {
        this.name = name;
        this.baseCost = cost;
    }

    public String getAssetInfo() {
        return String.format("%s: $%.2f", name, baseCost);
    }

    public abstract double getCurrentValue(); // 返回资产当前价值 (不同资产计算公式不同)
}