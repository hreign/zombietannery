<p align="center">
  <img alt="Versión del mod" src="https://img.shields.io/badge/mod_version-1.0.0-blue?style=flat-square">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1%20%7C%2026.2%20%7C%2026.3-3C8527?style=flat-square">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1.219%20%7C%2026.2.0.93%20%7C%2026.3.0.119-orange?style=flat-square">
</p>

<h1 align="center">Curtiduría de zombis</h1>

<p align="center">
  <a href="README.md"><img alt="English" src="https://img.shields.io/badge/English-README-2f81f7?style=flat-square"></a>
  <a href="README.zh.md"><img alt="简体中文" src="https://img.shields.io/badge/%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-README-d73a49?style=flat-square"></a>
  <a href="README.fr.md"><img alt="Français" src="https://img.shields.io/badge/Fran%C3%A7ais-README-2ea44f?style=flat-square"></a>
  <a href="README.jp.md"><img alt="日本語" src="https://img.shields.io/badge/%E6%97%A5%E6%9C%AC%E8%AA%9E-README-e36209?style=flat-square"></a>
  <a href="README.es.md"><img alt="Español" src="https://img.shields.io/badge/Espa%C3%B1ol-README-f1e05a?style=flat-square"></a>
</p>

Un pequeño mod de NeoForge que convierte los restos de los zombis en cuero utilizable.

Cuando los zombis mueren, sueltan **0–2 pieles podridas** (igual que la carne podrida, aumentado por el encantamiento Saqueo). Combina 4 pieles podridas para fabricar **cuero podrido**, luego combínalo con un cubo de agua para obtener **cuero podrido mojado** (el cubo de hierro se devuelve). Por último, fúndelo en un horno durante 10 segundos para obtener **cuero** original.

## Características

| | |
|---|---|
| Piel podrida | Soltada por zombis (y sus variantes) en pilas de **0–2**, igual que la carne podrida; Saqueo aumenta la cantidad. |
| Cuero podrido | Fabricado con **4 pieles podridas** en un patrón 2×2. |
| Cuero podrido mojado | Fabricado con **1 cuero podrido + 1 cubo de agua**, se **devuelve el cubo vacío**. |
| Cuero | Funde el **cuero podrido mojado** en un horno durante **10 segundos** (200 ticks). |

Una pestaña creativa dedicada llamada **Curtiduría de zombis** contiene los tres objetos, y los avances de desbloqueo de recetas hacen que las recetas aparezcan en el libro de recetas en cuanto el jugador obtiene los ingredientes necesarios.

## Idiomas compatibles

- Inglés (`en_us`)
- Chino simplificado (`zh_cn`)
- Francés (`fr_fr`)
- Japonés (`ja_jp`)
- Español (`es_es`)

## Versiones compatibles

Este repositorio compila un **jar independiente para cada versión de Minecraft**, porque los requisitos de Java, las API de NeoForge/Minecraft y los formatos de paquete de recursos/datos difieren:

| Minecraft | NeoForge | Java | Formato de paquete de recursos / datos |
|---|---|---|---|
| **1.21.1** | 21.1.219 | 21 | `34` / `48` |
| **26.2** | 26.2.0.93 | 25 | `88.0` / `107.1` |
| **26.3** | 26.3.0.119 | 25 | `97.1` / `121.0` |

Diferencias clave de API/formato gestionadas por las fuentes de cada versión:

- **1.21.1** – Java 21, `ResourceLocation`, nombres de directorio `data/<ns>/recipes` / `advancements`, ingredientes con forma de objeto, sin definiciones de objetos `assets/<ns>/items/`.
- **26.2 / 26.3** – Java 25, `Identifier`, `data/<ns>/recipe` / `advancement` en singular, ingredientes como cadena simple, `result.id`, y definiciones de objetos `assets/<ns>/items/`.
- **26.2 vs 26.3** – el criterio de avance `recipe_unlocked` usa `recipe` (singular) en 26.2 pero `recipes` en 26.3, por lo que esos archivos de avance están en el `src/main/resources` de cada versión.

Cada `pack.mcmeta` declara un rango de formato que cubre tanto las versiones del paquete de recursos como del paquete de datos de su versión de Minecraft, de modo que el mod se carga como paquete de recursos y de datos sin advertencias de compatibilidad.

Cada versión se verifica con `build` más `runGameTestServer` (la carga de recetas y la receta de fabricación que devuelve el cubo pasan).

## Requisitos

- Un JDK compatible con Gradle (los ejemplos siguientes usan la ruta del JDK 25 de esta máquina).
- Las versiones de Minecraft/NeoForge adecuadas indicadas arriba.

## Compilación

```bash
# Gradle debe ejecutarse en un JDK compatible. En esta máquina el JDK
# predeterminado es más antiguo, así que apunta JAVA_HOME al JDK 25.
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew build
```

Los jars se escriben en `dist/` en la raíz del repositorio:

```
dist/zombietannery-neoforge-1.21.1-1.0.0.jar
dist/zombietannery-neoforge-26.2-1.0.0.jar
dist/zombietannery-neoforge-26.3-1.0.0.jar
```

`dist/` está ignorado por Git. Ejecuta `./gradlew cleanDist` para eliminar los jars generados.

Compila o ejecuta una sola versión con una tarea de ruta de Gradle:

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:26.3:runClient
JAVA_HOME=/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :versions:1.21.1:runGameTestServer
```

## Publicación

Empuja una etiqueta anotada para activar el flujo de trabajo de publicación:

```bash
git tag -a v1.0.0 -m "Release v1.0.0"
git push origin v1.0.0
```

`.github/workflows/release.yml` compila los tres jars en el runner y crea una GitHub Release nombrada según la etiqueta. El cuerpo de la release es el mensaje de la etiqueta anotada. Las etiquetas ligeras también funcionan, pero producen un cuerpo vacío.

## Estructura del proyecto

```
.github/workflows/release.yml  compilación activada por etiqueta + GitHub Release
settings.gradle            incluye versions/1.21.1, 26.2 y 26.3
build.gradle               plugin ModDevGradle compartido + nombres de jar en dist
gradle.properties          id/nombre/versión del mod compartidos por cada versión
dist/                      salida de compilación, ignorada por Git
src/26x/                   Java + recursos + mods.toml compartidos por 26.2 y 26.3
  java/com/hreign/zombietannery/
    ZombieTannery.java            punto de entrada del mod + gestión de drops de zombis
    ModItems.java                 registro de objetos
    ModCreativeTabs.java          pestaña creativa
    ModRecipes.java               registro del serializador de recetas
    ZombieTanneryTests.java       game test de la receta que devuelve el cubo
    recipe/WetRottenLeatherRecipe.java  receta que devuelve el cubo vacío
  resources/                      recursos y datos (modelos, texturas, idiomas, recetas)
  templates/META-INF/neoforge.mods.toml
versions/1.21.1/            fuentes Java 21 (API 1.21.1 + formato de recursos)
versions/26.2/              proyecto Java 25, comparte src/26x; avances propios
versions/26.3/              proyecto Java 25, comparte src/26x; avances propios
tools/                      generador de texturas (escribe en src/26x y 1.21.1)
```

## Licencia

MIT
