# TFC: Records Backport

给 Minecraft Java 1.21.1 的 TerraFirmaCraft 加回 **Tears、Lava Chicken、Bounce、Flurry**，四张均为稀有（RARE，浅蓝色）。将构建生成的 JAR 放入 Prism 实例的 `minecraft/mods/` 后启动；多人游戏客户端和服务端都要装。已有 TFC 实例不用另外启用数据包或资源包，不需新开世界。

> [!Caution]
> 模组的开发高度依赖 AI 编程工具。虽然开发者已经对全部由 AI 生成的代码尽力做过人工审核，但是由于知识和精力所限，并不能保证没有任何问题。简而言之，您可以将本项目理解为许愿编程（Wish Coding）的产物。请谨慎使用该模组。

## 生存制作

取得 `tfc:blank_disc` 会解锁这四个工作台配方。空白唱片沿用 TFC 自己的配方：烟灰 `tfc:soot` + 玻璃板 `minecraft:glass_pane`。打开 3×3 合成格，中间放一张空白唱片，四角各放一份宝石粉，剩下四格各放一份辅料。

| 唱片 | 四角 ×4 | 四边 ×4 | 作者 | 曲目时长（秒） | 比较器 |
|---|---|---|---|---:|---:|
| Tears | 蓝宝石粉 | 盐粉 | Amos Roddy | 175 | 10 |
| Lava Chicken | 红宝石粉 | 羽毛 | Hyper Potions | 134 | 9 |
| Bounce | 黄玉粉 | 硫磺粉 | fingerspit | 234 | 8 |
| Flurry | 钻石粉 | 自然银粉 | Hyper Potions | 154 | 7 |

## 构建

需要 JDK 21、Python 3，以及 Prism Launcher 中的 Minecraft 1.21.1 和 26.4-pre-1 客户端及资源缓存。执行 `./gradlew build`，JAR 生成在 `build/libs/`。Prism 安装在其他位置时，可用 `PRISM_HOME` 指定含有 `assets`、`libraries` 和 `meta` 的目录。导入脚本从本地缓存读取并校验唱片素材。

将 TerraFirmaCraft 4.2.16 和 Patchouli 1.21.1-93-NEOFORGE 的 JAR 放入项目的 `run/mods/`，再运行 `./gradlew runGameTestServer`，即可验证配方、唱片机播放和比较器输出。

## 许可证

本项目源码采用 [MIT 许可证](LICENSE)。从 Minecraft 客户端导入的音频和贴图由各自的权利人授权。
