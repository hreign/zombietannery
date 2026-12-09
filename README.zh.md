<p align="center">
  <img alt="模组版本" src="https://img.shields.io/badge/mod_version-1.0.0-blue?style=flat-square">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1%20%7C%2026.2%20%7C%2026.3-3C8527?style=flat-square">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1.219%20%7C%2026.2.0.93%20%7C%2026.3.0.119-orange?style=flat-square">
</p>

<h1 align="center">僵尸制革厂</h1>

<p align="center">
  <a href="README.md"><img alt="English" src="https://img.shields.io/badge/English-README-2f81f7?style=flat-square"></a>
  <a href="README.zh.md"><img alt="简体中文" src="https://img.shields.io/badge/%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-README-d73a49?style=flat-square"></a>
  <a href="README.fr.md"><img alt="Français" src="https://img.shields.io/badge/Fran%C3%A7ais-README-2ea44f?style=flat-square"></a>
  <a href="README.jp.md"><img alt="日本語" src="https://img.shields.io/badge/%E6%97%A5%E6%9C%AC%E8%AA%9E-README-e36209?style=flat-square"></a>
  <a href="README.es.md"><img alt="Español" src="https://img.shields.io/badge/Espa%C3%B1ol-README-f1e05a?style=flat-square"></a>
</p>

一个小型 NeoForge 模组，可以把僵尸的额外掉落物变成可用的皮革。

僵尸死亡时掉落 **0–2 个腐皮**（与腐肉一致，抢夺附魔会增加数量）。将 4 个腐皮合成**腐皮革**，再与水桶合成
**湿腐皮革**（返还铁桶），最后放入熔炉烧制 10 秒即可得到原版**皮革**。

## 特性

| | |
|---|---|
| 腐皮 | 僵尸（及僵尸变种）死亡时掉落 **0–2 个**，与腐肉一致；抢夺附魔会增加数量。 |
| 腐皮革 | 由 **4 个腐皮**按 2×2 合成。 |
| 湿腐皮革 | 由 **1 个腐皮革 + 1 个水桶**合成，**返还空桶**。 |
| 皮革 | 将**湿腐皮革**放入熔炉烧制 **10 秒**（200 ticks）得到。 |

名为 **僵尸制革厂** 的专用创造模式物品栏包含全部三种物品；配方解锁进度会在玩家获得所需材料后让配方显示在配方书中。

## 支持的语言

- 英语（`en_us`）
- 简体中文（`zh_cn`）
- 法语（`fr_fr`）
- 日语（`ja_jp`）
- 西班牙语（`es_es`）

## 支持的版本

本仓库为每个 Minecraft 版本构建**独立的 jar**，因为 Java 要求、NeoForge/Minecraft API 以及资源包/数据包格式各不相同：

| Minecraft | NeoForge | Java | 资源包 / 数据包格式 |
|---|---|---|---|
| **1.21.1** | 21.1.219 | 21 | `34` / `48` |
| **26.2** | 26.2.0.93 | 25 | `88.0` / `107.1` |
| **26.3** | 26.3.0.119 | 25 | `97.1` / `121.0` |

各版本源码处理的关键 API/格式差异：

- **1.21.1** – Java 21、`ResourceLocation`、目录名 `data/<ns>/recipes` / `advancements`、对象形式的材料、没有 `assets/<ns>/items/` 物品定义。
- **26.2 / 26.3** – Java 25、`Identifier`、单数的 `data/<ns>/recipe` / `advancement`、纯字符串材料、`result.id`，以及 `assets/<ns>/items/` 物品定义。
- **26.2 与 26.3** – `recipe_unlocked` 进度条件在 26.2 使用 `recipe`（单数），在 26.3 使用 `recipes`（复数），因此这些进度文件放在各版本自己的 `src/main/resources` 中。

每个 `pack.mcmeta` 声明的格式范围同时覆盖该 Minecraft 版本的资源包和数据包版本，因此模组作为资源包和数据包加载时都不会出现兼容性警告。

每个版本都通过 `build` 加 `runGameTestServer` 验证（配方加载和返还空桶的合成配方均通过）。

## 环境要求

- Gradle 支持的 JDK（下方示例使用本机 JDK 25 的路径）。
- 上表对应的 Minecraft/NeoForge 版本。

## 构建

```bash
# Gradle 本身必须运行在其支持的 JDK 上。本机默认 JDK 较旧，因此把 JAVA_HOME 指向 JDK 25。
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew build
```

jar 输出到仓库根目录的 `dist/`：

```
dist/zombietannery-neoforge-1.21.1-1.0.0.jar
dist/zombietannery-neoforge-26.2-1.0.0.jar
dist/zombietannery-neoforge-26.3-1.0.0.jar
```

`dist/` 已被 Git 忽略。运行 `./gradlew cleanDist` 可删除生成的 jar。

使用 Gradle 路径任务构建或运行单个版本：

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:26.3:runClient
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:1.21.1:runGameTestServer
```

## 发布

推送附注标签即可触发发布工作流：

```bash
git tag -a v1.0.0 -m "Release v1.0.0"
git push origin v1.0.0
```

`.github/workflows/release.yml` 会在运行器上构建三个 jar，并创建以标签命名的 GitHub Release。发布正文为附注标签的内容。轻量标签也可使用，但发布正文为空。

## 项目结构

```
.github/workflows/release.yml  标签触发的构建 + GitHub Release
settings.gradle            包含 versions/1.21.1、26.2 和 26.3
build.gradle               共享 ModDevGradle 插件 + dist jar 命名
gradle.properties          各版本共享的模组 id/名称/版本
dist/                      构建输出，已被 Git 忽略
src/26x/                   26.2 和 26.3 共享的 Java + 资源 + mods.toml
  java/com/hreign/zombietannery/
    ZombieTannery.java            模组入口 + 僵尸掉落逻辑
    ModItems.java                 物品注册
    ModCreativeTabs.java          创造模式物品栏
    ModRecipes.java               配方序列化器注册
    ZombieTanneryTests.java       返还空桶配方的游戏测试
    recipe/WetRottenLeatherRecipe.java  返还空桶的配方
  resources/                      资源与数据（模型、贴图、语言、配方）
  templates/META-INF/neoforge.mods.toml
versions/1.21.1/            Java 21 源码（1.21.1 API + 资源格式）
versions/26.2/              Java 25 项目，共享 src/26x；独立进度文件
versions/26.3/              Java 25 项目，共享 src/26x；独立进度文件
tools/                      贴图生成器（写入 src/26x 和 1.21.1）
```

## 许可证

MIT
