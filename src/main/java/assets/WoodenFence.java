package main.java.assets;

// 围栏是农场的静止资产，它没有特殊功能（不需要接口），只涉及基础价值计算。
public class WoodenFence extends FarmAsset {
    private double length;

    public WoodenFence(String name, double cost, double length) {
        super(name, cost);
        this.length = length;
    }

    @Override
    public double getCurrentValue() {
        return baseCost * length;
    }
}
