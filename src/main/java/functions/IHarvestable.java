package main.java.functions;

// 适用对象：动物（产奶/蛋）、农作物（产果实）。
public interface IHarvestable {
    // 判断当前状态是否可以收获
    boolean isHarvestable();

    // 执行收获动作，返回收获的具体物品名称 (如 "5L Milk")
    String harvest();
}
