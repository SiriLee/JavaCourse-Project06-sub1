package test.java;

import main.java.assets.AppleTree;
import main.java.assets.DairyCow;
import main.java.assets.SmartReaper;
import main.java.assets.WoodenFence;
import main.java.system.FarmManager;

public class Main {
    public static void main(String[] args) {
        // 1) 创建农场管理器
        FarmManager farmManager = new FarmManager();

        // 2) 采购环节：创建资产
        DairyCow bessie = new DairyCow("Bessie", 1000, 500);
        SmartReaper reaperV1 = new SmartReaper("Reaper-V1", 5000, 0.8, 2);
        AppleTree appleTree1 = new AppleTree("AppleTree-1", 50, 5);
        // WoodenFence 构造参数是 (name, cost, length)，这里将每米单价 20 作为 cost 传入，长度 100。
        WoodenFence eastFence = new WoodenFence("EastFence", 20, 100);

        // 将资产加入 FarmManager
        farmManager.addAsset(bessie);
        farmManager.addAsset(reaperV1);
        farmManager.addAsset(appleTree1);
        farmManager.addAsset(eastFence);

        // 3) 盘点环节
        System.out.println("==== 盘点环节 ====");
        farmManager.printAllAssets();

        // 4) 运营第一天
        System.out.println("\n==== 运营第一天 ====");
        farmManager.dailyProcess();

        // 5) 特殊事件：给苹果树浇水后，再运营一天
        System.out.println("\n==== 特殊事件：给苹果树浇水 ====");
        appleTree1.water();

        System.out.println("\n==== 运营第二天 ====");
        farmManager.dailyProcess();

        /*
         * 预期输出片段（数值可能因格式化略有差异）：
         *
         * ==== 盘点环节 ====
         * 名称: Bessie, 基础成本: 1000.0, 当前估值: 8500.0
         * 名称: Reaper-V1, 基础成本: 4050.0, 当前估值: 4050.0
         * 名称: AppleTree-1, 基础成本: 50.0, 当前估值: 100.0
         * 名称: EastFence, 基础成本: 20.0, 当前估值: 2000.0
         *
         * ==== 运营第一天 ====
         * 对 Bessie 进行维护，花费 50.0 元。
         * 从 Bessie 收获到: 20L Milk
         * Reaper charged
         * 对 Reaper-V1 进行维护，花费 150.0 元。
         * AppleTree-1 今天无法收获。
         * 今日总维护费用: 200.0 元。
         *
         * ==== 运营第二天 ====
         * 对 Bessie 进行维护，花费 50.0 元。
         * 从 Bessie 收获到: 20L Milk
         * Reaper charged
         * 对 Reaper-V1 进行维护，花费 150.0 元。
         * 从 AppleTree-1 收获到: Box of Apples
         * 今日总维护费用: 200.0 元。
         */
    }
}
