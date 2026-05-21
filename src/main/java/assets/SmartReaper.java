package main.java.assets;

import main.java.functions.IMaintainable;

// 智能收割机继承自 FarmAsset，需要实现接口IMaintainable
public class SmartReaper extends FarmAsset implements IMaintainable {
    private double efficiency; // 收割效率 (如 0.8 代表 80%)
    private int yearOfService; // 已服役年限

    public SmartReaper(String name, double cost, double efficiency, int yearOfService) {
        super(name, cost);
        this.efficiency = efficiency;
        this.yearOfService = yearOfService;
    }

    // 价值 = baseCost * (0.9 的 yearOfService 次方)
    @Override
    public double getCurrentValue() {
        return baseCost * Math.pow(0.9, yearOfService);
    }

    // 费用固定为 150.0 (润滑与充电费)，打印 "Reaper charged"
    @Override
    public double performMaintenance() {
        System.out.println("Reaper charged");
        return 150.0;
    }

    // 增加显示效率和服役年限
    @Override
    public String getAssetInfo() {
        return String.format("%s: $%.2f, Efficiency: %.0f%%, Years of Service: %d",
                name, getCurrentValue(), efficiency * 100, yearOfService);
    }

    @Override
    public String getMaintenanceDetail() {
        return "Lubricate and charge the reaper";
    }
}
