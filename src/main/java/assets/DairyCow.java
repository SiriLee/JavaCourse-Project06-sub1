package main.java.assets;

import main.java.functions.IHarvestable;
import main.java.functions.IMaintainable;

// 奶牛是 FarmAsset，同时是 IMaintainable (吃草) 和 IHarvestable (产奶)。
public class DairyCow extends FarmAsset implements IMaintainable, IHarvestable {
    private double weight;
    private boolean isHungry = true;

    public DairyCow(String name, double cost, double weight) {
        super(name, cost);
        this.weight = weight;
    }

    // 价值 = baseCost + (weight * 15.0)
    @Override
    public double getCurrentValue() {
        return baseCost + (weight * 15.0);
    }

    // 1.每次维护费用为 weight * 0.1； 2.将 isHungry 设为 false
    @Override
    public double performMaintenance() {
        isHungry = false;
        return weight * 0.1;
    }

    @Override
    public boolean isHarvestable() {
        return isHungry == false;
    }

    // 1. 如果 isHungry 为 true，返回 null 或 提示信息 2. 否则返回 "20L Milk"，并将 isHungry 设为 true (产奶后会饿)
    @Override
    public String harvest() {
        if (isHungry) {
            return "The cow is too hungry to produce milk.";
        } else {
            isHungry = true;
            return "20L Milk";
        }
    }

    // 在父类信息基础上增加体重信息
    @Override
    public String getAssetInfo() {
        return super.getAssetInfo() + String.format(", Weight: %.2f kg", weight);
    }

    @Override
    public String getMaintenanceDetail() {
        return "Feed the cow with grass";
    }
}
