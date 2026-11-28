<p align="center">
  <img src="src/main/resources/icon.png" width="140" alt="Enchantment Plus">
</p>

# Enchantment Plus · 附魔增强

为 Minecraft 26.3 提供逐附魔等级配置（1–500）、附魔台/战利品/交易缩放、铁砧合并与可视化配置界面，Fabric 和 NeoForge 通用。<br>
Configurable enchantment maximum levels for Minecraft 26.3, with a Cloth Config screen and a JSON fallback.

Modrinth：https://modrinth.com/mod/enchantment-plus<br>
GitHub：https://github.com/locyne/EnchantmentPlus

## 特点

- **逐附魔等级**：每种附魔单独设置 1–500 级，特殊附魔自动限制在安全上限。
- **附魔台缩放**：30 级附魔台可出到配置上限（最高 500），实际取 min(单附魔上限, 台子上限)。
- **战利品 / 交易**：随机附魔等级可配置，图书管理员价格按等级计算并在 64 封顶。
- **铁砧**：同级单附魔书 +1 级，消耗 1 级经验；附魔/合并费用按等级比例缩放。
- **数字显示**：阿拉伯数字（默认）或罗马数字。
- **可视化配置**：Cloth Config 分类界面，带每项悬停说明；未安装时回退 JSON 编辑器。

## 兼容性

| 项目 | 支持 |
| --- | --- |
| Minecraft | 26.3 |
| 加载器 | Fabric Loader 0.20.1+ / NeoForge 26.3.0.117+ |
| Java | 25 |
| 可选依赖 | Cloth Config（可视化配置）、Mod Menu（Fabric 配置入口） |

## 安装

1. 从 [Releases](https://github.com/locyne/EnchantmentPlus/releases) 下载 `EnchantmentPlus_v1.4.0_26.3.jar`。
2. 放进 `mods/`（Fabric 或 NeoForge 通用）。
3. 首次启动生成 `config/enchantmentplus.json`。
4. Fabric 用 Mod Menu、NeoForge 用模组列表打开配置。

## 配置

- 图形界面修改后立即生效；也可以直接编辑 `config/enchantmentplus.json` 后重启。
- 默认：普通附魔 10 级、`tableMaxLevel` 10、`lootMaxLevel` 10、`displayMode` ARABIC。
- 等级 >255 时，客户端和服务端都需要安装本模组。

特殊硬上限（配置写更大也会被压回，完整原因见游戏内悬停说明）：

| 附魔 | 上限 | 说明 |
| --- | --- | --- |
| 忠诚 loyalty | 86 | >86 会绕圈无法拾取，>127 失效 |
| 多重射击 multishot | 18 | 18 级箭矢成完整圆形 |
| 快速装填 quick_charge | 5 | 5 级瞬间装填 |
| 冰霜行者 frost_walker | 14 | 14 级范围最大 |
| 穿透 piercing | 127 | >127 无法穿透 |
| 迅捷潜行 swift_sneak | 5 | 5 级达到步行速度 |
| 灵魂疾行 soul_speed | 100 | 速度上限保护 |
| 深海探索者 / 激流 | 3 | 原版上限 |
| 饵钓 lure | 5 | Java 版 >5 永远不上钩 |
| 无限、经验修补、精准采集、引雷、水下速掘、诅咒、火矢 | 1 | 只有 1 级有效果 |

## 构建

需要 JDK 25、一个 26.3 实例（版本 JSON、客户端 jar 与 libraries）和 PowerShell。

~~~powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
~~~

可用 `-McDir` / `-Version` 指定实例；产物为 `build/EnchantmentPlus_v1.4.0_26.3.jar`。

## 已知限制

- 铁砧合并只处理“两本书各 1 个附魔且相同、同级”的情况。
- 联机时客户端与服务端配置应一致。
- 附魔台只有 1–30 级三档报价，等级映射是线性的。
- 资源包的附魔书纹理扩展属于实例侧补丁，不在本模组内。

## English

Enchantment Plus makes enchantment max levels configurable (1–500) for Minecraft 26.3 on Fabric and NeoForge.

- Per-enchantment levels with wiki-based safety caps.
- Enchanting table, loot and librarian trade scaling; anvil book merging and level-scaled XP costs.
- Arabic or Roman numerals.
- Cloth Config settings screen, with a built-in JSON editor fallback.

## 许可

MIT © 2026 locyne。第三方声明见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。
