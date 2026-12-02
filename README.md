# 🚢 Hundir la Flota (Battleship) - Examen UT4

Aplicación de consola desarrollada en **Java** para el módulo de **Programación**. El proyecto simula el clásico juego de *Hundir la flota* entre dos jugadores, combinando la configuración manual o aleatoria de los tableros con una simulación automática de disparos por turnos hasta que uno de los jugadores pierde toda su flota.

---

## 📋 Características y Reglas del Juego

* **Sistema de coordenadas:** Basado en índice cero (`0`). La esquina superior izquierda del tablero corresponde a la posición `(0, 0)`.
* **Dimensiones del tablero:** Definidas mediante constantes (`ANCHURA_TABLERO` x `ALTURA_TABLERO`, por ejemplo `12x6`).
* **Flota por jugador:** Cada tablero alberga exactamente **3 barcos**.
* **Propiedades de los barcos:**
  * Longitud acotada entre `LONG_MIN_BARCO` y `LONG_MAX_BARCO` (ej. de `1` a `5`).
  * Vidas iniciales determinadas por la constante `VIDAS_BARCO` (ej. `3` vidas).
  * Colores disponibles: `ROJO`, `VERDE`, `AMARILLO`, `MAGENTA` y `CIAN` (el color `AZUL` está reservado exclusivamente para el agua).
* **Dinámica de partida:**
  1. Cada jugador configura sus 3 barcos eligiendo modo **Manual (`M`)** o **Automático (`A`)**.
  2. Se muestran ambos tableros iniciales por consola con colores ANSI.
  3. Se sortea el jugador inicial y se alternan turnos de disparos aleatorios (1 disparo por turno) hasta hundir los 3 barcos de un jugador.
  4. Se anuncia el ganador y el número total de turnos transcurridos.

---

## 🏗️ Arquitectura del Proyecto

El código está estructurado en tres paquetes principales siguiendo estrictamente las especificaciones de diseño:

```text
src/
└── es/masanz/ut4/examen/
    ├── app/
    │   └── Main.java          # Punto de entrada y bucle principal de la partida
    ├── entity/
    │   ├── Barco.java         # Modelo de barco, validaciones, impactos y estado
    │   └── Tablero.java       # Gestión de flota, colisiones, disparos y renderizado
    └── util/
        └── Util.java          # Constantes de configuración, colores ANSI y utilidades
```

### 1. `es.masanz.ut4.examen.entity.Barco`
Modela cada embarcación del tablero.
* **Atributos:** `x`, `y`, `esVertical`, `longitud`, `vidas`, `color`.
* **Constructores:**
  * `Barco(x, y, esVertical, longitud, color)`: Constructor que inicializa los atributos con valores proporcionados por el usuario. Aquí es dónde deberéis validar que se cumplen las reglas arriba indicadas.
  * `Barco()`: Constructor que inicializa el barco de forma automática con posiciones y atributos aleatorios en función de las reglas arriba indicadas.
* **Métodos principales:**
  * `estaEn(x, y)`: Devuelve true si el barco ocupa la posición (x, y) del tablero, y false en caso contrario.
  * `tocado(numBarco, nombreJugador)`: Resta una vida, muestra el aviso de impacto y llama a `hundido()` si llega a `0` vidas.
  * `hundido()`: Muestra el mensaje de hundimiento del barco.
  * `toString()`: Devuelve la descripción textual formateada con su color correspondiente.

### 2. `es.masanz.ut4.examen.entity.Tablero`
Gestiona el espacio de juego de cada participante y sus 3 barcos (`barco1`, `barco2`, `barco3`).
* **Constructor:** `Tablero(anchura, altura, nombreJugador)`.
* **Métodos principales:**
  * `sePuedeColocar(barco)`: Verifica que el barco no sobresalga de los límites del tablero.
  * `hayColision(barco1, barco2)`: Comprueba si dos barcos se solapan en alguna casilla.
  * `colocarBarco(barco)`: Valida límites y colisiones antes de asignar el barco al primer hueco libre (`barco1` → `barco2` → `barco3`).
  * `generarTablero()`: Bucle interactivo por consola para dar de alta los 3 barcos válidos en modo manual o automático.
  * `mostrarTablero()`: Imprime la cabecera, el listado de barcos (`toString()`) y la matriz visual coloreada (`[*]` para agua y `[1]`, `[2]`, `[3]` para los barcos).
  * `recibirDisparo(x, y)`: Evalúa si el disparo impacta en alguno de los barcos y actualiza su estado.
  * `haPerdido()`: Devuelve `true` cuando los 3 barcos tienen `0` vidas.

### 3. `es.masanz.ut4.examen.util.Util`
Centraliza las constantes globales del sistema:
* **Códigos ANSI:** `RESET`, `ROJO`, `VERDE`, `AMARILLO`, `AZUL`, `MAGENTA`, `CIAN`.
* **Parámetros de juego:** `ALTURA_TABLERO`, `ANCHURA_TABLERO`, `LONG_MAX_BARCO`, `LONG_MIN_BARCO`, `VIDAS_BARCO`.
* **Métodos:** `random(desde, hasta)` *(opcional)*.

### 4. `es.masanz.ut4.examen.app.Main`
Orquesta el flujo completo de la aplicación:
1. Instancia los dos tableros con las dimensiones constantes y los nombres de los jugadores.
2. Invoca `generarTablero()` y `mostrarTablero()` para ambos jugadores.
3. Selecciona aleatoriamente qué jugador empieza y alterna disparos aleatorios hasta que `haPerdido()` sea `true`.
4. Imprime el ganador final y el contador total de turnos.

---

## 💻 Ejemplo de Ejecución

### Configuración y visualización de tableros
```text
TABLERO DE DIMENSIONES: [12,6] de [Javier]
INTRODUCE DATOS PARA EL BARCO 1
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] A

[4,5] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.
...
*************************************
*        TABLERO DE Javier          *
*************************************

BARCO [1]: [4,5] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.
BARCO [2]: [0,1] en VERTICAL MIDE 2 y tiene 3 VIDAS.
BARCO [3]: [2,0] en VERTICAL MIDE 2 y tiene 3 VIDAS.

[*][*][3][*][*][*][*][*][*][*][*][*]
[2][*][3][*][*][*][*][*][*][*][*][*]
[2][*][*][*][*][*][*][*][*][*][*][*]
[*][*][*][*][*][*][*][*][*][*][*][*]
[*][*][*][*][*][*][*][*][*][*][*][*]
[*][*][*][*][1][1][*][*][*][*][*][*]
```

### Simulación de disparos y desenlace
```text
EL BARCO [3] DE Javier HA SIDO TOCADO...
EL BARCO [3] DE Javier HA SIDO TOCADO...
...
EL BARCO [2] DE Javier HA SIDO TOCADO...
¡Y HUNDIDO!

El ganador ha sido: [Enemigo] en [170] turnos.
```

---

## ⚠️ Restricciones de Implementación

* **Prohibido añadir elementos extra:** No se deben crear clases, atributos, constructores ni métodos adicionales a los especificados (salvo *getters* y *setters* necesarios).
* **Convenciones estrictas:** Respetar exactamente los nombres de paquetes, clases, métodos, tipos, visibilidad, nomenclatura *camelCase* y el uso correcto de `this.`.
