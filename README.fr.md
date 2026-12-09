<p align="center">
  <img alt="Version du mod" src="https://img.shields.io/badge/mod_version-1.0.0-blue?style=flat-square">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1%20%7C%2026.2%20%7C%2026.3-3C8527?style=flat-square">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1.219%20%7C%2026.2.0.93%20%7C%2026.3.0.119-orange?style=flat-square">
</p>

<h1 align="center">Tannerie de zombies</h1>

<p align="center">
  <a href="README.md"><img alt="English" src="https://img.shields.io/badge/English-README-2f81f7?style=flat-square"></a>
  <a href="README.zh.md"><img alt="简体中文" src="https://img.shields.io/badge/%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-README-d73a49?style=flat-square"></a>
  <a href="README.fr.md"><img alt="Français" src="https://img.shields.io/badge/Fran%C3%A7ais-README-2ea44f?style=flat-square"></a>
  <a href="README.jp.md"><img alt="日本語" src="https://img.shields.io/badge/%E6%97%A5%E6%9C%AC%E8%AA%9E-README-e36209?style=flat-square"></a>
  <a href="README.es.md"><img alt="Español" src="https://img.shields.io/badge/Espa%C3%B1ol-README-f1e05a?style=flat-square"></a>
</p>

Un petit mod NeoForge qui transforme les restes de zombies en cuir utilisable.

Lorsqu'un zombie meurt, il lâche **0 à 2 peaux pourries** (comme la chair de zombie, augmenté par l'enchantement Butin). Combinez 4 peaux pourries pour fabriquer du **cuir pourri**, puis combinez-le avec un seau d'eau pour obtenir du **cuir pourri trempé** (le seau en fer est rendu). Enfin, faites-le fondre dans un four pendant 10 secondes pour obtenir du **cuir** vanilla.

## Fonctionnalités

| | |
|---|---|
| Peau pourrie | Lâchée par les zombies (et leurs variantes) par pile de **0 à 2**, comme la chair de zombie ; Butin augmente la quantité. |
| Cuir pourri | Fabriqué à partir de **4 peaux pourries** dans un motif 2×2. |
| Cuir pourri trempé | Fabriqué à partir de **1 cuir pourri + 1 seau d'eau**, le **seau vide est rendu**. |
| Cuir | Faites fondre le **cuir pourri trempé** dans un four pendant **10 secondes** (200 ticks). |

Un onglet créatif dédié nommé **Tannerie de zombies** contient les trois objets, et les advancements de déblocage de recettes font apparaître les recettes dans le livre de recettes dès que le joueur obtient les ingrédients requis.

## Langues prises en charge

- Anglais (`en_us`)
- Chinois simplifié (`zh_cn`)
- Français (`fr_fr`)
- Japonais (`ja_jp`)
- Espagnol (`es_es`)

## Versions prises en charge

Ce dépôt construit un **jar séparé pour chaque version de Minecraft**, car les prérequis Java, les API NeoForge/Minecraft et les formats de packs de ressources/données diffèrent :

| Minecraft | NeoForge | Java | Format pack ressources / données |
|---|---|---|---|
| **1.21.1** | 21.1.219 | 21 | `34` / `48` |
| **26.2** | 26.2.0.93 | 25 | `88.0` / `107.1` |
| **26.3** | 26.3.0.119 | 25 | `97.1` / `121.0` |

Différences clés d'API/format gérées par les sources de chaque version :

- **1.21.1** – Java 21, `ResourceLocation`, noms de dossiers `data/<ns>/recipes` / `advancements`, ingrédients sous forme d'objet, pas de définitions d'objets `assets/<ns>/items/`.
- **26.2 / 26.3** – Java 25, `Identifier`, `data/<ns>/recipe` / `advancement` au singulier, ingrédients en chaîne simple, `result.id`, et définitions d'objets `assets/<ns>/items/`.
- **26.2 vs 26.3** – le critère d'advancement `recipe_unlocked` utilise `recipe` (singulier) en 26.2 mais `recipes` en 26.3, donc ces fichiers d'advancement résident dans les `src/main/resources` de chaque version.

Chaque `pack.mcmeta` déclare une plage de formats couvrant à la fois les versions du pack de ressources et du pack de données de sa version de Minecraft, afin que le mod se charge comme pack de ressources et comme pack de données sans avertissement de compatibilité.

Chaque version est vérifiée avec `build` plus `runGameTestServer` (le chargement des recettes et la recette de fabrication qui rend le seau passent).

## Prérequis

- Un JDK pris en charge par Gradle (les exemples ci-dessous utilisent le chemin du JDK 25 sur cette machine).
- Les versions Minecraft/NeoForge appropriées indiquées ci-dessus.

## Compilation

```bash
# Gradle doit lui-même s'exécuter sur un JDK qu'il prend en charge. Sur cette machine,
# le JDK par défaut est plus ancien, donc pointez JAVA_HOME vers le JDK 25.
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew build
```

Les jars sont écrits dans `dist/` à la racine du dépôt :

```
dist/zombietannery-neoforge-1.21.1-1.0.0.jar
dist/zombietannery-neoforge-26.2-1.0.0.jar
dist/zombietannery-neoforge-26.3-1.0.0.jar
```

`dist/` est ignoré par Git. Exécutez `./gradlew cleanDist` pour supprimer les jars générés.

Construire ou lancer une seule version avec une tâche de chemin Gradle :

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:26.3:runClient
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:1.21.1:runGameTestServer
```

## Publication

Poussez un tag annoté pour déclencher le workflow de publication :

```bash
git tag -a v1.0.0 -m "Release v1.0.0"
git push origin v1.0.0
```

`.github/workflows/release.yml` construit les trois jars sur le runner et crée une GitHub Release nommée d'après le tag. Le corps de la release est le message du tag annoté. Les tags légers fonctionnent aussi, mais produisent un corps vide.

## Structure du projet

```
.github/workflows/release.yml  compilation déclenchée par tag + GitHub Release
settings.gradle            inclut versions/1.21.1, 26.2 et 26.3
build.gradle               plugin ModDevGradle partagé + nommage des jars dans dist
gradle.properties          id/nom/version du mod partagés par chaque version
dist/                      sortie de compilation, ignorée par Git
src/26x/                   Java + ressources + mods.toml partagés par 26.2 et 26.3
  java/com/hreign/zombietannery/
    ZombieTannery.java            point d'entrée du mod + gestion des drops de zombies
    ModItems.java                 enregistrement des objets
    ModCreativeTabs.java          onglet créatif
    ModRecipes.java               enregistrement du sérialiseur de recette
    ZombieTanneryTests.java       game test de la recette qui rend le seau
    recipe/WetRottenLeatherRecipe.java  recette qui rend le seau vide
  resources/                      ressources et données (modèles, textures, langues, recettes)
  templates/META-INF/neoforge.mods.toml
versions/1.21.1/            sources Java 21 (API 1.21.1 + format de ressources)
versions/26.2/              projet Java 25, partage src/26x ; advancements propres
versions/26.3/              projet Java 25, partage src/26x ; advancements propres
tools/                      générateur de textures (écrit dans src/26x et 1.21.1)
```

## Licence

MIT
