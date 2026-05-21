package main.java.functions;

public interface IHarvestable {
    // 判断当前状态是否可以收获
    boolean isHarvestable();

    // 执行收获动作，返回收获的具体物品名称 (如 "5L Milk")
    String harvest();
}
