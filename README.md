<p align="center">
  <img alt="Mod version" src="https://img.shields.io/badge/mod_version-1.0.0-blue?style=flat-square">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1%20%7C%2026.2%20%7C%2026.3-3C8527?style=flat-square">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1.219%20%7C%2026.2.0.93%20%7C%2026.3.0.119-orange?style=flat-square">
</p>

<h1 align="center">Zombie Tannery / 僵尸制革厂</h1>

<p align="center">
  <a href="README.md"><img alt="English" src="https://img.shields.io/badge/English-README-2f81f7?style=flat-square"></a>
  <a href="README.zh.md"><img alt="简体中文" src="https://img.shields.io/badge/%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-README-d73a49?style=flat-square"></a>
  <a href="README.fr.md"><img alt="Français" src="https://img.shields.io/badge/Fran%C3%A7ais-README-2ea44f?style=flat-square"></a>
  <a href="README.jp.md"><img alt="日本語" src="https://img.shields.io/badge/%E6%97%A5%E6%9C%AC%E8%AA%9E-README-e36209?style=flat-square"></a>
  <a href="README.es.md"><img alt="Español" src="https://img.shields.io/badge/Espa%C3%B1ol-README-f1e05a?style=flat-square"></a>
</p>

A small NeoForge mod that turns zombie leftovers into usable leather.

When zombies die, they drop **0–2 Rotten Hides** (similar to Rotten Flesh, increased by the Looting enchantment). Combine 4 Rotten Hides to craft **Rotten Leather**, then combine it with a water bucket to make **Wet Rotten Leather** (the iron bucket is returned). Finally, smelt it in a furnace for 10 seconds to obtain the original **Leather**.

一个小型 NeoForge 模组，可以把僵尸的额外掉落物变成可用的皮革。

僵尸死亡时掉落 **0–2 个腐皮**（与腐肉一致，抢夺附魔会增加数量）。将 4 个腐皮合成**腐皮革**，再与水桶合成
**湿腐皮革**（返还铁桶），最后放入熔炉烧制 10 秒即可得到原版**皮革**。

## Features

| | |
|---|---|
| Rotten Hide / 腐皮 | Dropped by zombies (and zombie variants) in a stack of **0–2**, just like rotten flesh; Looting increases the count. |
| Rotten Leather / 腐皮革 | Crafted from **4 Rotten Hides** in a 2×2 pattern. |
| Wet Rotten Leather / 湿腐皮革 | Crafted from **1 Rotten Leather + 1 Water Bucket**, the **empty bucket is returned**. |
| Leather / 皮革 | Smelt **Wet Rotten Leather** in a furnace for **10 seconds** (200 ticks). |

A dedicated creative tab named **Zombie Tannery** contains all three items, and recipe
unlock advancements make the recipes appear in the recipe book as soon as the player
obtains the required ingredients.

## Supported languages

- English (`en_us`)
- 简体中文 (`zh_cn`)
- Français (`fr_fr`)
- 日本語 (`ja_jp`)
- Español (`es_es`)

## Supported versions

This repository builds a **separate jar for each Minecraft version**, because Java
requirements, NeoForge/Minecraft APIs, and resource/data pack formats differ:

| Minecraft | NeoForge | Java | Resource / data pack format |
|---|---|---|---|
| **1.21.1** | 21.1.219 | 21 | `34` / `48` |
| **26.2** | 26.2.0.93 | 25 | `88.0` / `107.1` |
| **26.3** | 26.3.0.119 | 25 | `97.1` / `121.0` |

Key API/format differences handled by the per-version sources:

- **1.21.1** – Java 21, `ResourceLocation`, directory names `data/<ns>/recipes` /
  `advancements`, object-shaped ingredients, no `assets/<ns>/items/` definitions.
- **26.2 / 26.3** – Java 25, `Identifier`, singular `data/<ns>/recipe` /
  `advancement`, plain-string ingredients, `result.id`, and
  `assets/<ns>/items/` item definitions.
- **26.2 vs 26.3** – the `recipe_unlocked` advancement criterion uses `recipe`
  (singular) in 26.2 but `recipes` in 26.3, so those advancement files live in
  each version's own `src/main/resources`.

Each `pack.mcmeta` declares a format range that covers both the resource and data
pack versions of its Minecraft version, so the mod loads as both a resource pack
and a data pack without compatibility warnings.

Each version is verified with `build` plus `runGameTestServer` (recipe loading and the
bucket-returning crafting recipe pass).

## Requirements

- A JDK supported by Gradle (the examples below use JDK 25's path on this machine).
- The appropriate Minecraft/NeoForge versions listed above.

## Building

```bash
# Gradle itself must run on a JDK that it supports. On this machine the default
# JDK is older, so point JAVA_HOME at JDK 25.
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew build
```

The jars are written to `dist/` at the repository root:

```
dist/zombietannery-neoforge-1.21.1-1.0.0.jar
dist/zombietannery-neoforge-26.2-1.0.0.jar
dist/zombietannery-neoforge-26.3-1.0.0.jar
```

`dist/` is ignored by Git. Run `./gradlew cleanDist` to remove the generated jars.

Build or run a single version with a Gradle path task:

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:26.3:runClient
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:1.21.1:runGameTestServer
```

## Releasing

Push an annotated tag to trigger the release workflow:

```bash
git tag -a v1.0.0 -m "Release v1.0.0"
git push origin v1.0.0
```

`.github/workflows/release.yml` builds all three jars on the runner and creates a
GitHub Release named after the tag. The release body is the annotated tag's
message. Lightweight tags still work, but produce an empty release body.

## Project layout

```
.github/workflows/release.yml  tag-triggered build + GitHub Release
settings.gradle            includes versions/1.21.1, 26.2 and 26.3
build.gradle               shared ModDevGradle plugin + dist jar naming
gradle.properties          mod id/name/version shared by every version
dist/                      build output, ignored by Git
src/26x/                   Java + resources + mods.toml shared by 26.2 and 26.3
  java/com/hreign/zombietannery/
    ZombieTannery.java            mod entry point + zombie drop handling
    ModItems.java                 item registration
    ModCreativeTabs.java          creative tab
    ModRecipes.java               recipe serializer registration
    ZombieTanneryTests.java       game test for the bucket-returning recipe
    recipe/WetRottenLeatherRecipe.java  recipe that returns the empty bucket
  resources/                      assets + data (models, textures, lang, recipes)
  templates/META-INF/neoforge.mods.toml
versions/1.21.1/            Java 21 sources (1.21.1 API + resource format)
versions/26.2/              Java 25 project, shares src/26x; own advancements
versions/26.3/              Java 25 project, shares src/26x; own advancements
tools/                      texture generator (writes to src/26x and 1.21.1)
```

## License

MIT
