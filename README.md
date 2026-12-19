# 终剑 Finalsword

Minecraft 1.20.1 · Forge 47.x · 匠魂 3（TConstruct）附属
需要 TConstruct 3.9+、Mantle 1.10+；当前版本按 Forge 47.4.28、TConstruct 3.12.1.231、Mantle 1.11.128 构建。

作者：眠（sleep）(用大肥鱼写的,我取的名字) · 许可：MIT · 版本：1.0.0

## 安装

把 `finalsword-1.0.0.jar` 放进 `mods` 文件夹，同时装好 TConstruct 和 Mantle。客户端和服务端都要装。

## 终剑 `finalsword:zhongjian`

可拼装的大剑，5 个部件：小剑刃 ×1、工具手柄 ×2、绑定结 ×1、大板 ×1，在工匠站 / 工匠砧按配方拼装。初始带 1 个能力槽和 4 个强化槽。

- 长按右键蓄力（拉弓姿势），蓄力时剑身分四段变亮。
- 松开后对周围 20 格内所有非玩家生物造成一次伤害：`玩家攻击伤害 × 2 × 蓄力比例`。
- 默认蓄满 20 tick（1 秒），半蓄 10 tick 约 1 倍伤害，满蓄 2 倍；范围是半径 20 格的球形范围。
- 与 **Tinkers' Levelling Addon**（1.20.1-1.5.0 测试）兼容：装了该插件且终剑带有 `improvable` 时，蓄力命中也会按插件规则（实际伤害 + 加成）给终剑加升级经验。

## 材料

### 海洋 `finalsword:ocean`

- **海洋锭** `finalsword:ocean_ingot`：铸造台上放海洋之心（消耗），倒入 100mB 熔融绿宝石（`tconstruct:molten_emerald`）→ 海洋锭 ×1。
- 海洋锭可以熔成 90mB 熔融海洋 `finalsword:molten_ocean`；熔融海洋配合锭铸模（金模或砂模）能浇回海洋锭，也可以直接浇筑海洋材料的部件（90mB）。
- 属性覆盖剑刃、手柄、绑定、握把、弓臂这些部位；剑刃 1450 耐久 / 3.2 攻击 / 7.5 挖掘速度（钻石级采矿），弓臂 1450 耐久 / 0.05 拉速 / 0.1 初速 / 0.15 精度。
- 特性：**液压**（匠魂自带）+ **本能释放** `finalsword:instinct_release`。每个海洋部件各给 1 级。
- 本能释放：用海洋材料做的终剑、匠魂弓 / 弩蓄满时自动松开（终剑按蓄力时间，弓按实际拉弓时间）；在水里或雨中攻击伤害 +50%，近战、箭矢和终剑的蓄力伤害都算。

### 海晶 `finalsword:sea_crystal`

- **海晶锭** `finalsword:sea_crystal_ingot`：冶炼炉合金——90mB 熔融海洋 + 100mB 熔融紫水晶（`tconstruct:molten_amethyst`，匠魂自带配方：1 颗紫水晶熔 100mB）→ 90mB 熔融海晶 `finalsword:molten_sea_crystal`；再用锭铸模（金模或砂模）把熔融海晶浇成海晶锭。
- 海晶锭能熔回 90mB 熔融海晶，也能用 90mB 熔融海晶直接浇筑海晶部件。
- 属性覆盖剑刃、手柄、绑定、握把、弓臂；剑刃 1500 耐久 / 3.4 攻击 / 8.0 挖掘速度（钻石级采矿），弓臂 1500 耐久 / 0.1 拉速 / 0.12 初速 / 0.15 精度，握把 0.15 精度 / 0.2 耐久 / 1.5 近战。
- 特性：**快速蓄力** `finalsword:rapid_charge`。每个海晶部件 +1 级，每级减少 10% 蓄力时间，最高减 90%。终剑的蓄力和弓的拉弓都算：
  - 5 个部件全是海晶的终剑 = 5 级，20 tick → 10 tick；
  - 弓臂 ×2 + 握把都用海晶 = 3 级，拉弓时间 −30%。

## 强化（修改器）

- **潮涌强化** `finalsword:tide_surge`：在工匠站用终剑 + 1 个潮涌核心（`minecraft:conduit`）强化，每次 +1 级，最高 4 级，每级占 1 个强化槽。终剑蓄力释放的范围每级 +50%：20 → 30 → 40 → 50 → 60 格。只对终剑生效。
- **迅捷** `finalsword:swiftness`：在工匠站用终剑或弓 / 弩 + 迅捷药水（普通、延长、加强任意一种，消耗）强化，最高 1 级，占 1 个强化槽。蓄力时移动不再减速（跳过原版蓄力时的移动输入 ×0.2）。终剑、匠魂长弓和弩都能用。
- **本能释放** `finalsword:instinct_release`：海洋材料的特性，不能单独贴。
- **快速蓄力** `finalsword:rapid_charge`：海晶材料的特性，不能单独贴。

## 流体与其他

- 新增流体：`finalsword:molten_ocean`（熔融海洋）、`finalsword:molten_sea_crystal`（熔融海晶）。目前没有对应的桶和液体块，只在冶炼炉、浇铸台等配方里用。
- 新增标签：物品 `forge:ingots/ocean`、`forge:ingots/sea_crystal`；流体 `forge:molten_ocean`、`forge:molten_sea_crystal`。
- 依赖只有 Forge、Mantle、TConstruct。客户端带一个 mixin（迅捷取消蓄力减速），仅客户端加载，不影响专用服务端。

## 从源码构建

源码在 `src/` 和 `res/`，`compile.sh`、`build.py`、`make_textures.py` 一并附上。

需要 JDK 17 和 Forge 47.4.28 的库；把 TConstruct 与 Mantle 的 jar 放到 `libs/tconstruct.jar`、`libs/mantle.jar`；装过 Tinkers Levelling Addon 的话再把它放到 `libs/tinkerslevellingaddon.jar`（仅编译时需要，运行时可没有）。然后：

```
export MC_LIBS="D:/pcl/.minecraft/libraries"   # 改成你本机的 .minecraft/libraries
bash compile.sh
python build.py
```

`compile.sh` 默认用 PATH 里的 `javac`，也可以用 `JAVAC=/path/to/javac` 指定。
