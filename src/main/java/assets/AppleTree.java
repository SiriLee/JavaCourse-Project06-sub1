package main.java.assets;

import main.java.functions.IHarvestable;

// 苹果树既是资产，又是可收获的作物
public class AppleTree extends FarmAsset implements IHarvestable {
    private int age;
    private boolean isWatered = false;

    public AppleTree(String name, double cost, int age) {
        super(name, cost);
        this.age = age;
    }

    public void water() {
        isWatered = true;
    }

    // 计算公式：baseCost + (age * 10)
    @Override
    public double getCurrentValue() {
        return baseCost + (age * 10);
    }

    // 逻辑：当 age > 3 (3年以上结果) 且 isWatered 为 true 时返回 true。
    @Override
    public boolean isHarvestable() {
        return age > 3 && isWatered;
    }

    // 逻辑：若可收获，返回字符串 "Box of Apples"，并将 isWatered 重置为 false；否则返回 null。
    @Override
    public String harvest() {
        if (isHarvestable()) {
            isWatered = false;
            return "Box of Apples";
        }
        return null;
    }
}
