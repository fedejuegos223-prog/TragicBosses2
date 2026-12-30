# tragicbosses - Contenido del mod y registro de cambios
(Para cualquier persona o IA que continúe el trabajo.)

Minecraft 1.19.2, Forge 43, mappings oficiales, Java 17. Port de jefes de TragicMC 2 (TragicNeko), GPL-3.0.

## Reglas del proyecto
- Ningún jefe repite poderes de otro jefe.
- Todos los items miden 16x16 px. Excepción pedida por el autor: los corazones son sus dibujos de 32x32.
- Todos los jefes mueren con la animación de Aegar (rayos del color de cada jefe).
- No modificar Aegar salvo que el autor lo pida.
- Trabajar los jefes de uno en uno; no hacer cambios sin que el autor lo pida.
- Actualizar este archivo en cada cambio.

## Organización
- Desde 0.7.0 todo se compila desde `src/`. La carpeta `base/` (jar 0.4.0) ya no se usa.
- `src/main/java/com/tragicbosses/`: Aegar y Claymation. `apis/`: Apis.
- `DeathRays`: rayos de muerte compartidos. Logros en `data/tragicbosses/advancements/`.
- `BossArmorItem` y `ArmorShapes`: armaduras con relieve de los tres jefes.
- `build.gradle` (tarea `modFinal`) deja el jar en `build/dist/`. GitHub Actions: `.github/workflows/build.yml`.
- Este archivo se incluye también dentro del .jar final.

## The Overlord (1.0.0, sin probar)
- Modelos y texturas ORIGINALES. Tres formas en una entidad (`phase`): capullo 665, combate 1000, núcleo 665.
  Solo el núcleo suelta botín, logro y experiencia. Daño recibido tope 40 por golpe.
- Capullo: enjambre (se dispersa de un golpe), defensores, pulso. Combate: hackeo (mezcla la barra rápida),
  garfio, salto, anomalía. Núcleo: morteros, anomalía, enjambre; solo se lo daña cuando baja.
- Huevo (filas): bloque de netherita, estrella del Nether, bloque de netherita / cristal del End, lágrima
  de ghast, cristal del End / netherita, estrella, netherita. Logro "El fin del dominio".
- Pestaña creativa del mod: `OverlordRegistry.TAB` (incluye todo item del namespace; los nuevos entran solos).

## Cómo agregar algo en el futuro
- Cada jefe nuevo: archivos propios `NombreRegistry/Client/Entity/...` (ver `Skultar*`), sin tocar los demás.
- Sumar idiomas, modelos de item, receta, logro y entrada en `hunter.json`; forma de armadura en `ArmorShapes`.
- Subir la versión en `build.gradle` y `mods.toml`.

## Enyvil (0.14.0, probado)
- Modelo y textura ORIGINALES (no cambiarlos), escala 2.55. Vida 600 (+20 en furia), armadura 10, golpe 24.
- Poderes originales: rayo oscuro (13, con marca), rayo tractor (se corta con 15 de daño o tapándose),
  tormenta en furia, cristal oscuro que lo cura (se rompe de un golpe). Texturas `textures/effect/enyvil_*`.
- Huevo (filas): bloque de diamante, estrella del Nether, bloque de diamante / lingote de netherita,
  lágrima de ghast, lingote de netherita / obsidiana llorosa, ojo de ender, obsidiana llorosa.
- Logro "Cerrar el ojo". Archivos `Enyvil*`.

## Time Controller (0.13.0)
- Vida 465 (+20 en furia), armadura 18, golpe 18 (debilidad), modelo ORIGINAL (17 cubos flotantes, ~3.8 bloques): no cambiarlo. 500 de experiencia.
- Poderes: agujas de reloj que barren (12, se saltan), rebobinado (te devuelve donde estabas hace 4 s, 8),
  reloj de arena que estalla (14, radio 3.5, avisa 2 s). Texturas en `textures/effect/time_*.png`.
- Archivos `Time*`. Huevo (filas): bloque de oro, reloj, bloque de oro / perla de ender, lágrima de ghast,
  perla de ender / bloque de oro, bloque de esmeralda, bloque de oro. Logro "Fuera del tiempo".

## Skultar (0.12.0, probado; 0.13.0 corrige la guadaña)
- Vida 295 (+20 en furia), armadura 20, golpe 20 (marchita), 500 de experiencia, 3.6 bloques.
- Poderes: guadaña bumerán (13), siega en arco (16, se cura 8), alza 3 esqueletos, sentencia de muerte
  (18 tras 3 s; se evita haciéndole 10 de daño o rompiendo la línea de visión).
- Archivos propios `Skultar*` (registro aparte, como Apis). Barra de hueso con calaveras.
- Huevo (filas): diamante, calavera de esqueleto wither, diamante / bloque de hueso, lágrima de ghast,
  bloque de hueso / diamante, bloque de hueso, diamante.
- Logro "Burlar a la muerte".

## Polaris (0.10.0, probado)
- Vida 160 (+20 en furia), 3.1 bloques, golpe 18, armadura 14 de noche y 0 de día. Flota.
- Poderes: estrellas fugaces (12, máximo 3, con marca), invisibilidad, teletransporte, clones bajo media
  vida (desaparecen de un golpe), robo de experiencia, ceguera con el golpe (excepción a "no repetir"
  pedida por el autor). No cambia la hora del mundo.
- Barra `PolarisBossBar`. Corazón, armadura con aureola y cristales giratorios (`PolarisArmorModel`), logro.
- Huevo (filas): diamante, obsidiana llorosa, diamante / ojo de ender, lágrima de ghast, ojo de ender /
  diamante, obsidiana llorosa, diamante.
- Daño del Yeti desde 0.10.0: golpe 19, picos 15, carámbano 11, aliento 3, rugido 6.

## Empariah / Yeti (0.9.x)
- Vida 185 (+20 en furia), armadura 22, golpe 19 (0.10.0), 500 de experiencia, unos 4 bloques. Modelo nuevo (`EmpariahModel`).
- Poderes: aliento helado (2 por segundo y congela, 3 s), rugido (4 y empuja, bajo media vida),
  picos de hielo en línea (12), carámbanos con marca previa (8, un solo golpe por tanda).
- Barra celeste con copos (`FrostBossBar`). Suelta corazón y armadura (protección como netherite).
- Huevo (filas): diamante, hielo azul, diamante / cubo de nieve en polvo, lágrima de ghast, cubo de nieve
  en polvo / diamante, hielo azul, diamante.
- Logro "El invierno termina" (`kill_empariah.json`), sumado a `hunter.json`.

## Claymation (0.8.0)
- Vida 200, armadura 18, daño 20 (0.9.0), 500 de experiencia. Altura 3.3 bloques. Golem de arcilla (`ClayModel`).
- Ya NO se transforma en Apis. Poderes propios (`ClaymationEntity`): bolas de barro (`MudBall`: lentitud y
  ceguera breve), hundimiento (charco que emerge bajo el jugador; invulnerable como charco), trampa de arcilla,
  remodelarse (recupera 20; un golpe de 8 o más lo interrumpe), devolver efectos dañinos, inmune a proyectiles.
- Barra naranja con arcilla picada (`ClayBossBar`); en furia se oscurece y se agrieta.
- Suelta corazón y armadura de Claymation. Huevo (filas): magma, terracota, magma / vara de blaze,
  lágrima de ghast, vara de blaze / magma, terracota, magma.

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

- 0.8.0 (probada por el autor: funciona perfecto): Claymation con poderes propios, modelo nuevo, 3.3 bloques y barra
  naranja; receta con terracota; muerte estilo Aegar en Apis; logros "Cristal roto", "El sol se apaga",
  "De vuelta al barro" y "Cazador de tragedias"; iconos de armadura con borde definido.
  Al agregar un jefe: sumar su logro y su criterio en `hunter.json`.

- 0.9.0 (probada: texturas bien tras subir 6 imágenes que faltaban; ataques de hielo poco visibles): Empariah completo; corazones nuevos de los 4 jefes; Claymation
  golpe 20, emerger 16, bola de barro 9; `mods.toml` corregido. Compilar siempre desde cero (el jar 0.8.0
  traía clases viejas: BossModel, BossRenderer, ShifterBase).

- 0.9.1 (probada: funciona): ataques del Yeti visibles. `IceShard`/`IceShardRenderer`
  (picos y carámbanos 3D con bloques de hielo, círculo de aviso) y cono de aliento en `EmpariahRenderer`.
  `BossModel.java` y `ShifterBase.java` no se usan: borrarlos si siguen en el repositorio.

- Regla: los ataques de todos los jefes deben verse claramente (figuras 3D o rayos, no solo partículas).
- 0.10.0 (pendiente de compilar y probar): Polaris completo y subida de daño del Yeti.

- 0.10.0: probada por el autor sin errores.
- 0.11.0 (pendiente de compilar y probar): Kitsunakuma. EmpariahModel, EmpariahArmor y FrostBossBar se
  reconstruyeron desde el jar 0.10.0 porque faltaba su código fuente; comprobar el Yeti. Borradas texturas viejas.

- 0.11.1 (pendiente de compilar y probar): Kitsunakuma ya no suma colas (4 fijas), armadura con 1 cola.
  0.11.0 probada: ataques bien; faltaban imágenes (subidas aparte) y la receta del huevo.

## Kitsunakuma (0.11.0)
- Vida 105 (+20 en furia), armadura 12, golpe 15, 500 de experiencia, unos 3 bloques. Modelo original
  (`KitsuneGeometry`) con 4 colas siempre; en furia se encienden llamas azules en las puntas.
- Poderes: bolas de energía negra (`DarkOrb`, 11), teletransporte con llamarada naranja (excepción a "no
  repetir" pedida por el autor), latigazo de colas (13), mareo (náuseas), espejismo (15). Ataca más rápido
  con menos vida.
- Barra `FoxBossBar`. Corazón 32x32, armadura con orejas y 1 cola, logro `kill_kitsunakuma`.
- Huevo (filas): diamante, farol de almas, diamante / polvo de blaze, lágrima de ghast, polvo de blaze /
  diamante, farol de almas, diamante.

- 0.11.1: probada por el autor.
- 0.12.0 (pendiente de compilar y probar): Skultar completo.
- Regla: nombrar los .zip con el nombre del mod y la versión. Revisar que no falte ninguna textura.

- 0.13.0 (pendiente de compilar y probar): Time Controller y guadaña de Skultar sostenida en la mano.

- 0.13.1 (pendiente de compilar y probar): Time Controller vuelve a su modelo y textura originales.

- 0.14.0 (pendiente de compilar y probar): Enyvil; Time Controller detiene el tiempo (2 s, se evita
  saliendo del reloj; excepción a "no repetir" pedida por el autor).

- 1.0.0 (pendiente de compilar y probar): The Overlord y pestaña creativa. Los 10 jefes están hechos.
- Archivos sin uso a borrar a mano en GitHub: `BossModel.java`, `BossRenderer.java`, `ShifterBase.java`.

## Pendientes
- Jefes: Enyvil, The Overlord, 
  Professor Nekoid NO va.
- Vida acordada: Claymation 200, Empariah 185, Enyvil 600, Kitsunakuma 105, The Overlord 665 a 1000,
  Polaris 160, Skultar 295, Time Controller 465.
- Al final: el autor enviará voces y gemidos (.ogg) de cada jefe. Preguntar antes de tocar el audio de Aegar.
