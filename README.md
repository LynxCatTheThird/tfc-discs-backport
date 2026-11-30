# TFC: Disc Backport

为 Minecraft Java Edition 1.21.1 的 TerraFirmaCraft 补回新版 Minecraft 新增的唱片。

> [!Caution]
> 模组的开发高度依赖 AI 编程工具。虽然开发者已尽力对所有 AI 生成的代码进行人工审核，但受知识和精力所限，并不能保证没有任何问题。简而言之，您可以将本项目理解为许愿编程（Wish Coding）的产物。请谨慎使用该模组。

## 制作

获得 `tfc:blank_disc` 后，会解锁以下工作台配方。空白唱片沿用 TFC 自己的配方：烟灰 `tfc:soot` + 玻璃板 `minecraft:glass_pane`。在 3×3 合成格中，中间放一张空白唱片，四角各放一份宝石粉，剩下四格各放一份辅料。

| 唱片                                                                                         | 四角材料 | 四边材料 | 作者          | 曲目时长（秒） | 比较器信号强度 |
| -------------------------------------------------------------------------------------------- | -------- | -------- | ------------- | -------------: | -------------: |
| [Tears](https://zh.minecraft.wiki/w/%E9%9F%B3%E4%B9%90%E5%94%B1%E7%89%87Tears)               | 蓝宝石粉 | 盐粉     | Amos Roddy    |            175 |             10 |
| [Lava Chicken](https://zh.minecraft.wiki/w/%E9%9F%B3%E4%B9%90%E5%94%B1%E7%89%87Lava_Chicken) | 红宝石粉 | 羽毛     | Hyper Potions |            134 |              9 |
| [Bounce](https://zh.minecraft.wiki/w/%E9%9F%B3%E4%B9%90%E5%94%B1%E7%89%87Bounce)             | 黄玉粉   | 硫磺粉   | fingerspit    |            234 |              8 |
| [Flurry](https://zh.minecraft.wiki/w/%E9%9F%B3%E4%B9%90%E5%94%B1%E7%89%87Flurry)             | 钻石粉   | 自然银粉 | Hyper Potions |            154 |              7 |

## 构建

需要 JDK 21、Python 3，以及 Prism Launcher 中安装的 Minecraft 1.21.1 与 26.4-pre-1 客户端和对应的资源缓存。执行 `./gradlew build`，JAR 生成在 `build/libs/`。Prism 安装在其他位置时，可用 `PRISM_HOME` 指定含有 `assets`、`libraries` 和 `meta` 的目录。[项目中的素材导入脚本](./tools/import_media.py)从本地缓存读取并校验唱片素材。

将 TerraFirmaCraft 4.2.16 和 Patchouli 1.21.1-93-NEOFORGE 的 JAR 放入项目的 `run/mods/`，再运行 `./gradlew runGameTestServer`，即可验证配方、唱片机播放和比较器输出。

## 许可证

本项目源码采用 [MIT 许可证](LICENSE)。从 Minecraft 客户端导入的音频和贴图版权归各自权利人所有，不在本项目 MIT 许可证覆盖范围内。
