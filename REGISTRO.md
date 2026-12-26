# tragicbosses - Contenido del mod y registro de cambios
(Para cualquier persona o IA que continúe el trabajo.)

Minecraft 1.19.2, Forge 43, mappings oficiales, Java 17. Port de jefes de TragicMC 2 (TragicNeko), GPL-3.0.

## Reglas del proyecto
- No modificar Aegar salvo que el autor lo pida.
- Trabajar los jefes de uno en uno; no hacer cambios sin que el autor lo pida.
- Actualizar este archivo en cada cambio.

## Organización
- Desde 0.7.0 todo se compila desde `src/`. La carpeta `base/` (jar 0.4.0) ya no se usa.
- `src/main/java/com/tragicbosses/`: Aegar y Claymation. `apis/`: Apis.
- `BossArmorItem` y `ArmorShapes`: armaduras con relieve de los tres jefes.
- `build.gradle` (tarea `modFinal`) deja el jar en `build/dist/`. GitHub Actions: `.github/workflows/build.yml`.
- Este archivo se incluye también dentro del .jar final.

## Claymation (0.7.x, sin probar)
- Vida 200, 500 de experiencia. Forma de arcilla (inmune a proyectiles, devuelve efectos dañinos, salta)
  y forma Apis (`ShifterBase`, independiente del Apis de `apis/`). El original tenía 9 formas.
- Furia a media vida (+20). Muerte estilo dragón.
- Suelta: corazón y armadura de Claymation (protección como netherite).
- Huevo (receta, filas): bloque de magma, piedra luminosa, bloque de magma / vara de blaze,
  lágrima de ghast, vara de blaze / bloque de magma, piedra luminosa, bloque de magma.

## Aegar
- Vida 200, daño 26, armadura 24, 500 de experiencia. Tiene cristal y mortero (ver clases Aegar*).
- Suelta: corazón de Aegar y armadura de Aegar (4 piezas).
- Armadura: protección 3/8/6/3, dureza 3, resistencia a empuje 0.1.
- Barra de vida propia (`BossBarOverlay`).
- Huevo (receta, filas): esmeralda_bloque, ojo de ender, esmeralda_bloque / linterna marina,
  lágrima de ghast, linterna marina / esmeralda_bloque, diamante, esmeralda_bloque.

## Apis (`src/main/java/com/tragicbosses/apis/`)
- Vida 215, daño 12, velocidad 0.375, rango 32, armadura 16 (mitad de noche), sin retroceso,
  inmune a fuego, explosiones y caídas. Tope de 25 de daño por golpe de jugador. 550 de experiencia.
- Daño no proyectil reducido al 42.5 %. Golpearlo cuerpo a cuerpo gasta el objeto o daña al jugador.
- Ataques: embestidas (a veces explosivas), superpisotón, bolas de fuego, bombas solares (`SolarBomb`),
  escudo reflectante, fuego al golpear con media vida o menos.
- Suelta: corazón de Apis (objeto sin función, como el de Aegar) y armadura de Apis (4 piezas).
- Armadura (`ApisArmor`): protección 3/8/6/3, dureza 2, resistencia a empuje 0.05, encantabilidad 18.
- Barra de vida dorada con brillitos (`ApisBossBar`). Pecho con pechera estilo netherite (textura).
- Huevo (receta, filas): bloque de oro, polvo de blaze, bloque de oro / bloque de redstone,
  lágrima de ghast, bloque de redstone / bloque de oro, carga ígnea, bloque de oro.

## Historial
- 0.5.0: Apis añadido (compilado y probado por el autor: funcionó muy bien). Vida 160, 1000 de exp.
- 0.6.0 (pendiente de compilar y probar): vida de Apis 215; exp 550; drops y armadura de Apis;
  iconos y capas nuevas de la armadura de Aegar (recoloreadas); receta nueva del huevo de Aegar y
  receta del huevo de Apis; barra dorada; pechera en el pecho de Apis.

- 0.7.0 (pendiente de compilar y probar): ahora todo el mod se compila desde `src/` (ya no usa `base/`).
  Claymation (vida 200; arcilla y forma Apis; corazón, armadura y receta). Armaduras con relieve
  (`ArmorShapes`, `BossArmorItem`) e iconos nuevos para Aegar, Apis y Claymation.

- 0.7.1 (pendiente de compilar y probar): corregido el cierre del juego "Failed to create model for
  tragicbosses:apis". La forma Apis de Claymation usaba el mismo nombre de capa que `ApisModel`;
  ahora usa `claymation_apis` (capa y textura).

## Pendientes
- Jefes: Empariah (Yeti), Enyvil, Kitsunakuma, The Overlord, Polaris, Skultar, Time Controller.
  Professor Nekoid NO va.
- Vida acordada: Claymation 200, Empariah 185, Enyvil 600, Kitsunakuma 105, The Overlord 665 a 1000,
  Polaris 160, Skultar 295, Time Controller 465.
- Al final: el autor enviará voces y gemidos (.ogg) de cada jefe. Preguntar antes de tocar el audio de Aegar.
