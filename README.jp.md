<p align="center">
  <img alt="MOD バージョン" src="https://img.shields.io/badge/mod_version-1.0.0-blue?style=flat-square">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1%20%7C%2026.2%20%7C%2026.3-3C8527?style=flat-square">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1.219%20%7C%2026.2.0.93%20%7C%2026.3.0.119-orange?style=flat-square">
</p>

<h1 align="center">ゾンビ製革所</h1>

<p align="center">
  <a href="README.md"><img alt="English" src="https://img.shields.io/badge/English-README-2f81f7?style=flat-square"></a>
  <a href="README.zh.md"><img alt="简体中文" src="https://img.shields.io/badge/%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-README-d73a49?style=flat-square"></a>
  <a href="README.fr.md"><img alt="Français" src="https://img.shields.io/badge/Fran%C3%A7ais-README-2ea44f?style=flat-square"></a>
  <a href="README.jp.md"><img alt="日本語" src="https://img.shields.io/badge/%E6%97%A5%E6%9C%AC%E8%AA%9E-README-e36209?style=flat-square"></a>
  <a href="README.es.md"><img alt="Español" src="https://img.shields.io/badge/Espa%C3%B1ol-README-f1e05a?style=flat-square"></a>
</p>

ゾンビの残り物を使用可能な革に変える小さな NeoForge MOD です。

ゾンビが死亡すると **0～2 個の腐った皮** をドロップします（腐肉と同じで、ドロップ増加のエンチャントで数量が増えます）。4 個の腐った皮をクラフトして **腐った革** を作り、水入りバケツと組み合わせて **濡れた腐った革** にします（鉄のバケツは返却されます）。最後に furnace で 10 秒焼くとバニラの **革** が得られます。

## 機能

| | |
|---|---|
| 腐った皮 | ゾンビ（および亜種）が死亡時に **0～2 個** ドロップ。腐肉と同じで、ドロップ増加で数量が増加。 |
| 腐った革 | **腐った皮 4 個** を 2×2 でクラフト。 |
| 濡れた腐った革 | **腐った革 1 個 + 水入りバケツ 1 個** でクラフト。**空のバケツを返却**。 |
| 革 | **濡れた腐った革** を furnace で **10 秒**（200 ticks）焼く。 |

**ゾンビ製革所** という専用のクリエイティブタブに 3 つのアイテムが入っています。レシピ解放の進捗により、プレイヤーが必要な材料を入手するとレシピブックにレシピが表示されます。

## 対応言語

- 英語（`en_us`）
- 簡体字中国語（`zh_cn`）
- フランス語（`fr_fr`）
- 日本語（`ja_jp`）
- スペイン語（`es_es`）

## 対応バージョン

このリポジトリは Minecraft のバージョンごとに **独立した jar** をビルドします。Java の要件、NeoForge/Minecraft の API、リソースパック/データパックの形式が異なるためです。

| Minecraft | NeoForge | Java | リソースパック / データパック形式 |
|---|---|---|---|
| **1.21.1** | 21.1.219 | 21 | `34` / `48` |
| **26.2** | 26.2.0.93 | 25 | `88.0` / `107.1` |
| **26.3** | 26.3.0.119 | 25 | `97.1` / `121.0` |

各バージョンのソースが扱う主な API/形式の違い：

- **1.21.1** – Java 21、`ResourceLocation`、ディレクトリ名 `data/<ns>/recipes` / `advancements`、オブジェクト形式の材料、`assets/<ns>/items/` のアイテム定義なし。
- **26.2 / 26.3** – Java 25、`Identifier`、単数形の `data/<ns>/recipe` / `advancement`、文字列形式の材料、`result.id`、`assets/<ns>/items/` のアイテム定義。
- **26.2 と 26.3** – `recipe_unlocked` 進捗の条件は 26.2 では `recipe`（単数形）、26.3 では `recipes`（複数形）を使用するため、これらの進捗ファイルは各バージョンの `src/main/resources` に配置されています。

各 `pack.mcmeta` は、その Minecraft バージョンのリソースパックとデータパックの両方のバージョンをカバーする形式範囲を宣言しているため、MOD は互換性警告なしでリソースパックおよびデータパックとして読み込まれます。

各バージョンは `build` と `runGameTestServer` で検証されています（レシピの読み込みとバケツを返却するクラフトレシピが通過します）。

## 必要条件

- Gradle がサポートする JDK（以下の例ではこのマシンの JDK 25 のパスを使用）。
- 上記の対応する Minecraft/NeoForge バージョン。

## ビルド

```bash
# Gradle 自体はサポートする JDK 上で実行する必要があります。このマシンの
# デフォルト JDK は古いため、JAVA_HOME を JDK 25 に設定します。
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew build
```

jar はリポジトリルートの `dist/` に出力されます：

```
dist/zombietannery-neoforge-1.21.1-1.0.0.jar
dist/zombietannery-neoforge-26.2-1.0.0.jar
dist/zombietannery-neoforge-26.3-1.0.0.jar
```

`dist/` は Git で無視されます。`./gradlew cleanDist` で生成された jar を削除できます。

Gradle のパスタスクで単一バージョンをビルドまたは実行：

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:26.3:runClient
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:1.21.1:runGameTestServer
```

## リリース

注釈付きタグをプッシュするとリリースワークフローが起動します：

```bash
git tag -a v1.0.0 -m "Release v1.0.0"
git push origin v1.0.0
```

`.github/workflows/release.yml` はランナー上で 3 つの jar をビルドし、タグ名の GitHub Release を作成します。リリース本文は注釈付きタグのメッセージです。軽量タグも使用できますが、リリース本文は空になります。

## プロジェクト構成

```
.github/workflows/release.yml  タグで起動するビルド + GitHub Release
settings.gradle            versions/1.21.1、26.2、26.3 を含む
build.gradle               共有 ModDevGradle プラグイン + dist の jar 命名
gradle.properties          各バージョンで共有する MOD の id/名前/バージョン
dist/                      ビルド出力、Git で無視
src/26x/                   26.2 と 26.3 で共有する Java + リソース + mods.toml
  java/com/hreign/zombietannery/
    ZombieTannery.java            MOD エントリポイント + ゾンビのドロップ処理
    ModItems.java                 アイテム登録
    ModCreativeTabs.java          クリエイティブタブ
    ModRecipes.java               レシピシリアライザー登録
    ZombieTanneryTests.java       バケツ返却レシピのゲームテスト
    recipe/WetRottenLeatherRecipe.java  空のバケツを返却するレシピ
  resources/                      アセットとデータ（モデル、テクスチャ、言語、レシピ）
  templates/META-INF/neoforge.mods.toml
versions/1.21.1/            Java 21 ソース（1.21.1 API + リソース形式）
versions/26.2/              Java 25 プロジェクト、src/26x を共有；独自の advancements
versions/26.3/              Java 25 プロジェクト、src/26x を共有；独自の advancements
tools/                      テクスチャ生成ツール（src/26x と 1.21.1 に書き込み）
```

## ライセンス

MIT
