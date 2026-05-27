# 接口与抽象类基础
## Task1
### 1.定义抽象类 `FarmAsset`
这是本题的源代码：[FarmAsset.java](src/main/java/assets/FarmAsset.java)

### 2.定义接口
这是本题的源代码：
- [IMaintainable.java](src/main/java/functions/IMaintainable.java)
- [IHarvestable.java](src/main/java/functions/IHarvestable.java)

## Task2
### 1.实现木围栏 `WoodenFence` 类
这是本题的源代码：[WoodenFence.java](src/main/java/assets/WoodenFence.java)

### 2.实现苹果树 `AppleTree` 类
这是本题的源代码：[AppleTree.java](src/main/java/assets/AppleTree.java)

### 3.实现奶牛 `DairyCow` 类
这是本题的源代码：[DairyCow.java](src/main/java/assets/DairyCow.java)

### 4.实现智能收割机 `SmartReaper` 类
这是本题的源代码：[SmartReaper.java](src/main/java/assets/SmartReaper.java)

## Task3
### 任务目标
设计 FarmManager 类，实现统一资产管理、资产盘点（输出名称、基础成本、当前估值）以及日常运营模拟（自动维护可维护资产、收获可收获资产）。最终通过 Main 类模拟“农场发家史”剧本，验证系统功能。

### Vibe-coding记录：
- [chat.json](chat.json)

### 发现的问题与修改
1. `printAllAssets()` 输出格式错误

    - 问题：`getAssetInfo()` 返回的字符串已包含名称和基础成本，但 `printf` 又单独打印了 `getBaseCost()`，导致信息重复。

    - 修改：直接打印 `getAssetInfo()` 和估值，或调整格式。最终改为：
        `System.out.printf("%s, 当前估值: %.1f%n", a.getAssetInfo(), a.getCurrentValue());`

2. 维护与收获的顺序

    - 问题：奶牛在 `dailyProcess()` 中先维护（喂食）后收获，导致收获时 `isHungry` 为 `false`，可以产奶。这符合逻辑：先喂饱再挤奶。但如果反过来，饥饿时收获会失败。当前顺序是合理的，无需调整。

3. 苹果树收获后状态重置

    - 问题：`AppleTree.harvest()` 已将 `isWatered` 重置为 `false`，但初始代码未在 `dailyProcess()` 中处理 `null` 返回值。

    - 修改：在收获后判断返回值是否为 `null`，若 `null` 则输出“收获失败”。但苹果树的 `harvest()` 总是返回 `"Box of Apples"`，所以不会 `null`。为了通用性，增加 `null` 检查。

4. 维护费用累计不准确

    - 问题：`totalMaintenanceCost` 在每次 `dailyProcess()` 开始时重置为 `0`，但若一天内多次调用，会丢失历史。按需求只需打印当日费用，正确。

5. 类型转换冗余

    - 问题：`((FarmAsset) m).getAssetInfo()` 中 `m` 已经是 `IMaintainable`，但实现类同时是 `FarmAsset`，强制转换安全但不优雅。

    - 修改：直接使用 `a.getAssetInfo()`，因为 `a` 就是 `FarmAsset` 类型，无需转换。

### 1.设计农场管家 `FarmManager`
这是本题的源代码：[FarmManager.java](src/main/java/system/FarmManager.java)

### 2.编写场景测试
这是本题的源代码：[Main.java](src/test/java/Main.java)

运行结果：
```cmd
javac -encoding utf-8 -d out -sourcepath src src\test\java\Main.java

java -cp out test.java.Main
```
```text
==== 盘点环节 ====
名称: Bessie, 基础成本: 1000.0, 当前估值: 8500.0
名称: Reaper-V1, 基础成本: 4050.0, 当前估值: 4050.0
名称: AppleTree-1, 基础成本: 50.0, 当前估值: 100.0
名称: EastFence, 基础成本: 20.0, 当前估值: 2000.0

==== 运营第一天 ====
对 Bessie 进行维护，花费 50.0 元。
从 Bessie 收获到: 20L Milk
Reaper charged
对 Reaper-V1 进行维护，花费 150.0 元。
AppleTree-1 今天无法收获。
今日总维护费用: 200.0 元。

==== 特殊事件：给苹果树浇水 ====

==== 运营第二天 ====
对 Bessie 进行维护，花费 50.0 元。
从 Bessie 收获到: 20L Milk
Reaper charged
对 Reaper-V1 进行维护，花费 150.0 元。
从 AppleTree-1 收获到: Box of Apples
今日总维护费用: 200.0 元。
```
