# Wither Zombie

![Build](../../actions/workflows/build.yml/badge.svg)

Mod de **Fabric** para **Minecraft 1.21.x** que añade el **Zombi Wither**.

<img src="docs/texture.png" width="160" alt="Textura del Zombi Wither">

## Características

- Mismo modelo que el zombie normal (brazos levantados al ver al jugador incluidos).
- Misma IA que el zombie vanilla (hereda de `Zombie`).
- **No se quema con el sol.**
- **Aplica el efecto Wither (10 s)** al golpear.
- **Aparece en las fortalezas del Nether.**
- Inmune al fuego y la lava.
- Suelta carne podrida y carbón.
- **Huevo generador** en la pestaña de creativo *Huevos generadores*
  (también: `/summon witherzombie:wither_zombie`).

## Instalación

1. Instala [Fabric Loader](https://fabricmc.net/use/) para Minecraft 1.21.x.
2. Instala [Fabric API](https://modrinth.com/mod/fabric-api).
3. Descarga el `.jar` desde [Releases](../../releases) y ponlo en la carpeta `mods/`.

## Compilar

Requiere JDK 21.

```
./gradlew build
```

El jar queda en `build/libs/` (usa el que no termina en `-sources`).
Para probarlo en desarrollo: `./gradlew runClient`.

## Publicar una versión

```
git tag v1.0.0
git push origin v1.0.0
```

GitHub Actions compila y crea la release con el `.jar` adjunto.

## Cómo funciona

| Requisito | Dónde |
|---|---|
| Misma IA / modelo | `WitherZombie extends Zombie`, renderer basado en `ZombieRenderer` |
| Sin quemarse al sol | `isSunSensitive()` devuelve `false` |
| Efecto Wither al golpear | `doHurtTarget()` |
| Spawn en fortalezas | `data/minecraft/worldgen/structure/fortress.json` |

> Nota: `fortress.json` reemplaza el archivo vanilla, así que puede chocar con otros mods que cambien los spawns de la fortaleza.

## Licencia

CC0-1.0
