package main.java.functions;

// 适用对象：动物（需要喂食）、机器（需要维修/充电）。
public interface IMaintainable {
    // 执行维护动作，并返回本次维护产生的费用
    double performMaintenance();

    // 返回维护内容的文本描述 (如 "更换机油", "喂食牧草")
    String getMaintenanceDetail();
}
