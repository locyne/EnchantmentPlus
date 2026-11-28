# EnchantmentPlus（附魔增强）v1.4.0 — Minecraft 26.3

Fabric + NeoForge 通用（单 jar 双元数据），作者 locyne。

## v1.4.0 变更

- Java 包名由 `com.xaeka.enchantmentplus` 迁移为 `com.locyne.enchantmentplus`（模组 ID、配置路径、行为均不变）。
- 版本号 1.4.0，jar 名 EnchantmentPlus_v1.4.0_26.3.jar。

## v1.3.1 变更

- 修正饵钓（lure）硬上限：Java 版超过 5 级等待时间 ≤0，会永远不上钩，因此上限设为 5，默认 5。
- 载入旧配置时会自动把超出新上限的值夹回并写回文件。
- 版本号 1.3.1，jar 名 EnchantmentPlus_v1.3.1_26.3.jar。

## v1.3.0 变更

- 附魔列表每项新增悬停说明：显示可赋予等级范围，特殊附魔额外说明上限原因。
- 取消附魔台 50 级的硬上限，`tableMaxLevel` 现在可设到 500（仍受每种附魔自身上限限制）。
- Mod 元数据恢复为纯英文。
- 版本号 1.3.0，jar 名 EnchantmentPlus_v1.3.0_26.3.jar。

## v1.2.0 变更

- 新增 Cloth Config 可视化配置界面（分类 + 开关 + 数字输入框），安装 Cloth Config 和 Mod Menu 后在模组列表点击配置按钮即可；未安装 Cloth Config 时回退到内置 JSON 编辑器。
- 模组名称与简介改为中英双语（Fabric/NeoForge 的元数据本身不支持按语言切换，这是加载器限制；界面文案会跟随游戏语言）。
- 版本号 1.2.0，jar 名 EnchantmentPlus_v1.2.0_26.3.jar。

## v1.1.0 变更

- 默认显示改为阿拉伯数字（displayMode=ARABIC）。
- 普通附魔默认最高 10 级；附魔台/战利品/村民交易默认上限也改为 10。
- 特殊附魔硬上限按 wiki 修正（见下表）。
- 新增游戏内配置界面（JSON 编辑器）：Mod Menu → Enchantment Plus → Config；NeoForge：模组列表 → Enchantment Plus → Config。保存后立即生效，也会写回 config/enchantmentplus.json。
- 铁砧附魔/合并的经验消耗按“原版最高级 = 配置最高级”等比缩放（锋利 V 原版 5 级 → 配置 10 级时锋利 X 仍是 5 级）。
- 作者改为 locyne，版本 1.1.0，jar 命名改为 EnchantmentPlus_v1.1.0_26.3.jar。

## 默认值

| 项目 | 默认 |
|---|---|
| displayMode | ARABIC |
| tableMaxLevel | 10 |
| lootMaxLevel | 10 |
| creativeAllLevelsCap | 10 |
| anvilCombine / anvilCombineCost | true / 1 |
| 普通附魔 | 10 |
| 多重射击 | 5（上限 18） |
| 灵魂疾行 | 5（上限 100） |

## 硬上限（即使配置更大也会被压回）

| 附魔 | 上限 | 依据 |
|---|---|---|
| 忠诚 loyalty | 86 | >86 会绕圈无法拾取，>127 失效 |
| 多重射击 multishot | 18 | 18 级箭矢成完整圆形 |
| 快速装填 quick_charge | 5 | 5 级瞬间装填 |
| 冰霜行者 frost_walker | 14 | 14 级范围最大 |
| 穿透 piercing | 127 | >127 无法穿透 |
| 迅捷潜行 swift_sneak | 5 | 5 级达到步行速度 |
| 灵魂疾行 soul_speed | 100 | 速度上限保护 |
| 深海探索者 depth_strider | 3 | 原版上限 |
| 穿刺 impaling | 500 | 无机制上限 |
| 水下呼吸 respiration | 500 | 无机制上限 |
| 无限/经验修补/精准采集/引雷/多重射击(1级语义)/水下速掘/诅咒/火矢 | 1 | 只有 1 级有意义 |
| 其它 | 500 | 可调 |

## 安装

把 EnchantmentPlus_v1.1.0_26.3.jar 放进 mods/（Fabric 或 NeoForge）。
首次启动生成 config/enchantmentplus.json；从 v1.0.0 升级会自动备份旧文件为 enchantmentplus.json.v1.bak 并生成 v2 默认值。

## 配置

字段：configVersion / displayMode / tableMaxLevel / lootMaxLevel / anvilCombine / anvilCombineCost / creativeAllLevelsCap / unknownEnchantmentMaxLevel / enchantments{id:level}。

- 改 JSON 后重启（冷修改），或在游戏内 GUI 里改并保存（立即生效）。
- 等级 >255 需要客户端和服务端都装本模组。
- 铁砧合并只处理“两本书各 1 个附魔且相同、同级”的情况。

## Re-covered 附魔书纹理

已把两个实例里的 Re-covered.zip 内 assets/minecraft/items/enchanted_book.json 的每个附魔等级区间从原版上限扩展到 1~500（备份为 Re-covered.zip.bak）。
这样 10 级以上的附魔书仍会使用对应附魔的书皮，而不是退回默认书皮。

## 构建

    powershell -ExecutionPolicy Bypass -File build.ps1

产物：build/EnchantmentPlus_v1.1.0_26.3.jar。
