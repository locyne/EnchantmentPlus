# Enchantment Plus · 附魔增强

![Enchantment Plus icon](src/main/resources/icon.png)

Minecraft 26.3 · Fabric + NeoForge 通用 · 作者 locyne

Enchantment Plus is a Fabric/NeoForge mod for Minecraft 26.3 that makes enchantment maximum levels configurable (1–500), scales the enchanting table, loot and librarian trades, adds anvil book merging with level-scaled XP costs, and ships a Cloth Config settings screen with a built-in JSON editor fallback.

## 功能

- **逐附魔配置等级**：每种附魔单独设置 1–500 级，特殊附魔自动限制在安全上限。
- **附魔台缩放**：30 级附魔台按比例映射到配置上限，可到 500 级（仍受单附魔上限限制）。
- **战利品 / 村民交易**：随机附魔等级上限可配置，图书管理员价格按等级计算并在 64 封顶。
- **铁砧合并**：两本同级、单附魔的附魔书合成高一级，固定 1 级经验，不超过配置上限。
- **铁砧费用缩放**：把某个附魔的上限调高后，达到新上限所需的经验仍接近原版最高级的消耗。
- **数字显示**：阿拉伯数字或罗马数字（1 / I、106 / CVI），默认阿拉伯数字。
- **可视化配置**：安装 Cloth Config 后可在 Mod Menu / NeoForge 模组列表打开分类配置界面；未安装时回退到内置 JSON 编辑器。
- **中英文界面**：GUI 文案跟随游戏语言；模组元数据保持英文。

## 环境要求

| 项目 | 要求 |
|---|---|
| Minecraft | 26.3 |
| 加载器 | Fabric Loader 0.20.1+ 或 NeoForge 26.3.0.117+ |
| Java | 25（游戏自带运行时即可） |
| 可选 | Cloth Config（可视化配置）、Mod Menu（Fabric 配置入口） |

## 安装

1. 把 EnchantmentPlus_v1.4.0_26.3.jar 放进 mods/。
2. 首次启动生成 config/enchantmentplus.json。
3. Fabric 与 NeoForge 共用同一个 jar，不需要分别下载。

从 v1.0.0 升级时，旧配置会备份为 enchantmentplus.json.v1.bak 并生成 v2 默认值；从 v1.3.1 起，超出硬上限的旧值会在加载时自动夹回并写回文件。

## 配置

### 图形界面

- Fabric：Mod Menu → Enchantment Plus → 配置按钮。
- NeoForge：模组列表 → Enchantment Plus → Config。
- 需要 Cloth Config；没有 Cloth Config 时打开内置 JSON 编辑器。
- 保存后立即生效，并写回 config/enchantmentplus.json；也可以直接改文件后重启（冷修改）。

### 配置字段

| 字段 | 默认 | 说明 |
|---|---|---|
| configVersion | 2 | 配置版本，用于自动迁移 |
| displayMode | ARABIC | ARABIC 或 ROMAN |
| tableMaxLevel | 10 | 附魔台最高等级，1–500 |
| lootMaxLevel | 10 | 战利品/交易随机附魔最高等级 |
| anvilCombine | true | 是否启用同级附魔书 +1 |
| anvilCombineCost | 1 | 合并消耗的经验等级 |
| creativeAllLevelsCap | 10 | 创造模式“所有等级”总览的上限 |
| unknownEnchantmentMaxLevel | -1 | 未列出的附魔：-1 表示保持原版上限 |
| enchantments | 见下 | 附魔 ID → 最高等级 |

### 默认等级

- 普通附魔默认 10 级；
- 多重射击、灵魂疾行默认 5 级；
- 有更低硬上限的附魔默认等于其硬上限（例如无限 1 级、深海探索者 3 级、饵钓 5 级）。

### 硬上限

硬上限是模组内置的安全上限：配置写得再大也会被压回，目的是避免原版机制在过高等级下出现异常。

| 附魔 | 硬上限 | 原因 |
|---|---|---|
| 忠诚 loyalty | 86 | 超过 86 级三叉戟回收时会绕圈无法拾取，超过 127 级完全失效 |
| 多重射击 multishot | 18 | 18 级箭矢形成完整圆形，再高会向反方向发射 |
| 快速装填 quick_charge | 5 | 5 级即可瞬间装填 |
| 冰霜行者 frost_walker | 14 | 14 级冰面范围达到最大 |
| 穿透 piercing | 127 | 超过 127 级箭矢无法穿透实体 |
| 迅捷潜行 swift_sneak | 5 | 5 级达到正常步行速度 |
| 灵魂疾行 soul_speed | 100 | 速度过快会失控 |
| 深海探索者 depth_strider | 3 | 原版上限，更高无额外效果 |
| 激流 riptide | 3 | 原版上限，更高无额外效果 |
| 饵钓 lure | 5 | Java 版超过 5 级等待时间 ≤0，会永远不上钩 |
| 无限、经验修补、精准采集、引雷、水下速掘、诅咒、火矢 | 1 | 只有 1 级有效果 |
| 穿刺 impaling、水下呼吸 respiration 及其它普通附魔 | 500 | 无机制上限 |

### 附魔台说明

附魔台实际给出的等级 = min（该附魔配置上限，tableMaxLevel）。
例如锋利设为 500、tableMaxLevel 设为 500，30 级附魔台就能出 500 级锋利；默认两者都是 10。

### 铁砧费用缩放

铁砧附魔/合并的经验费用会按“原版最高级 / 配置最高级”的比例缩放：
原版锋利 V 需要 5 级经验，配置锋利上限为 10 时，锋利 X 仍约需 5 级；上限 500 时也不会出现 500 级的天价费用。

## 已知限制

- 等级超过 255 的附魔需要客户端和服务端都安装本模组；原版客户端收到会报错。
- 铁砧合并只处理“两本书各只有 1 个附魔且附魔相同、等级相同”的情况；多附魔书仍走原版逻辑。
- 联机时客户端与服务端的配置应保持一致，否则附魔台预览可能与服务端结果不同。
- 附魔台只有 1–30 级的三档报价，等级映射是线性的，低等级台子不会直接给到高等级。
- Re-covered 等资源包的附魔书纹理扩展属于实例侧补丁，不在本模组内；模组本身只负责等级逻辑。

## 从源码构建

本项目针对 26.3 未混淆客户端，使用纯 javac + PowerShell，不依赖 Gradle。

需要：JDK 25、一个 26.3 实例（含版本 JSON、客户端 jar 与 libraries）、Windows PowerShell。

~~~powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
~~~

自定义实例路径或版本目录：

~~~powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1 -McDir "C:\path\.minecraft" -Version "26.3-Fabric_GA"
~~~

产物：build/EnchantmentPlus_v1.4.0_26.3.jar。

说明：libs/fml-loader-12.0.17.jar 是 NeoForged FancyModLoader 的编译期依赖（LGPL-2.1），仅为离线构建方便而随仓库提供；来源为 maven.neoforged.net。

## 项目结构

~~~text
src/main/java/com/locyne/enchantmentplus/
  EnchantmentPlusConfig.java     配置、硬上限、等级/显示逻辑
  AnvilTweaks.java               铁砧合并与费用缩放
  ConfigScreen.java              内置 JSON 编辑器（回退）
  client/ClothConfigScreen.java  Cloth Config 可视化界面
  client/ConfigScreens.java      Cloth / JSON 屏幕选择
  fabric/                        Fabric 入口与 Mod Menu 集成
  neoforge/                      NeoForge 入口与配置界面注册
  mixin/                         附魔等级、附魔台、战利品、铁砧 Mixin
src/main/resources/
  fabric.mod.json                Fabric 元数据
  META-INF/neoforge.mods.toml    NeoForge 元数据
  enchantmentplus.*.mixins.json  平台各自的 Mixin 配置
  assets/enchantmentplus/lang/   en_us / zh_cn
build.ps1                        构建脚本
~~~

## 分支与版本

| 分支 | 用途 |
|---|---|
| master | 稳定发布 |
| release | 预发布 |
| dev | 日常开发 |
| feature/* | 功能分支，从 dev 迁出，测试后合并回 dev |

版本号遵循 vMAJOR.MINOR.PATCH；jar 命名格式为 EnchantmentPlus_v<version>_26.3.jar。

## 更新日志

见 [CHANGELOG.md](CHANGELOG.md)。

## 许可

MIT © 2026 locyne。

硬上限与机制说明参考 [中文 Minecraft Wiki](https://zh.minecraft.wiki/) 对应附魔页面。

## 免责声明

本项目为非官方模组，与 Mojang Studios / Microsoft 无关；Minecraft 是 Mojang 的商标。
第三方依赖与致谢见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。
