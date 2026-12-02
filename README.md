# 🚢 Hundir la flota

La aplicación simula el juego básico de **hundir la flota** entre dos jugadores, donde cada uno coloca estratégicamente sus barcos en su tablero y se turnan disparando hasta que todos los barcos de un jugador son hundidos.

---

## 📋 Reglas

* **Únicamente** se podrán implementar las clases, atributos, constructores y métodos aquí definidos.
* **Únicamente** se deberá implementar en cada método **LO QUE SE PIDE** en cada uno de ellos. Es decir, no se debe implementar lo que te piden en un método en otro distinto.
* Se podrán realizar tantos **getters** y **setters** cómo consideréis necesario.
* Se deberán obtener **todos los mensajes de la aplicación del ejecutable facilitado**.
* La primera posición tanto en horizontal como en vertical será la `0`. De tal manera que, la primera casilla del tablero corresponderá con la posición `(0, 0)`.
* Las dimensiones de un tablero vendrán dadas por las constantes `ALTURA_TABLERO` y `ANCHURA_TABLERO`.
* La longitud de un barco nunca podrá ser menor que `LONG_MIN_BARCO` ni mayor que `LONG_MAX_BARCO`.
* Todos los barcos tendrán al principio tantas vidas cómo indique `VIDAS_BARCO`.
* Los colores disponibles para elegir en un barco serán: `ROJO`, `VERDE`, `AMARILLO`, `MAGENTA` y `CIAN`.
* El color `AZUL` será para representar agua y **nunca** podrá ser empleado para representar el color de un barco.

---

## 🏗️ Clases del proyecto

### ⛵ 1. Clase Barco
La clase `Barco` modela a los barcos que se colocan en el tablero. Estará en el paquete `es.masanz.ut4.examen.entity`.

* **📌 Atributos:**
  * `x`: Coordenada X de la posición inicial del barco en el tablero.
  * `y`: Coordenada Y de la posición inicial del barco en el tablero.
  * `esVertical`: Indica si el barco está colocado en posición vertical.
  * `longitud`: Longitud del barco (número de casillas que ocupa).
  * `vidas`: Número de impactos que puede recibir antes de ser hundido.
  * `color`: Color del barco para diferenciarlo visualmente en el tablero.

* **🔨 Constructores:**
  * `Barco(x, y, esVertical, longitud, color)`: Constructor que inicializa los atributos con valores proporcionados por el usuario. **Aquí es dónde deberéis validar que se cumplen las reglas arriba indicadas.**
  * `Barco()`: Constructor que inicializa el barco de forma automática con posiciones y atributos aleatorios en función de las reglas arriba indicadas.

* **⚙️ Métodos:**
  * `estaEn(x, y)`: Devuelve `true` si el barco ocupa la posición `(x, y)` del tablero, y `false` en caso contrario.
  * `tocado(numBarco, nombreJugador)`: Si le quedan vidas, pierde una y muestra por pantalla que ha sido tocado **tal y cómo se muestra en el ejemplo**. En caso de quedarse sin vida, deberá invocar al método `hundido()`.
  * `hundido()`: Muestra un mensaje **tal y cómo se muestra en el ejemplo** indicando que el barco ha sido hundido.
  * `toString()`: Devuelve una representación textual del barco, mostrando su posición, orientación, longitud y vidas restantes, **tal y cómo se muestra en el ejemplo**.

---

### 🗺️ 2. Clase Tablero
La clase `Tablero` gestiona la colocación de barcos, la interacción con ellos, y la representación visual del tablero. Estará en el paquete `es.masanz.ut4.examen.entity`.

* **📌 Atributos:**
  * `anchura`: Ancho del tablero.
  * `altura`: Alto del tablero.
  * `nombreJugador`: Nombre del jugador o dueño del tablero.
  * `barco1`, `barco2`, `barco3`: Barcos colocados en el tablero.

* **🔨 Constructor:**
  * `Tablero(anchura, altura, nombreJugador)`: Constructor que inicializa las dimensiones del tablero y el nombre del jugador.

* **⚙️ Métodos:**
  * `sePuedeColocar(barco)`: Verifica si un barco encaja dentro de las dimensiones del tablero, en cuyo caso devolverá `true` y en caso contrario, `false`.
  * `hayColision(barco1, barco2)`: Determina si dos barcos están colisionando entre sí, en cuyo caso devolverá `true` y en caso negativo, `false`.
  * `colocarBarco(barco)`: Intenta colocar un barco en el tablero. En caso de colocarlo de manera exitosa devolverá `true` y en caso de no poder, `false`. Para ello, primero se deberá validar si el barco encaja en las dimensiones del tablero (llamando al método `sePuedeColocar`). En caso de que se pueda colocar, asignará el barco recibido por parámetro al primer barco sin asignar que se localice (es decir, primero asignará el barco a `barco1`, después a `barco2` y finalmente a `barco3`) verificando que no colisione con los otros que ya existan (llamado al método `hayColision`). En caso de intentar asignar más barcos de los que tiene el tablero, deberá mostrarse un mensaje de error por consola. **Tener en cuenta** que a este método se le llamará varias veces hasta tener los 3 barcos que necesita el tablero para jugar.
  * `mostrarTablero()`: Muestra una representación visual del tablero y los barcos ayudándote del método `toString` de barco, ya que se deberán mostrar con el color que le corresponde a cada barco **tal y cómo se muestra en el ejemplo**. Además, la representación visual de los barcos se realizará con el color que se le haya asignado a cada uno de ellos. También, en el tablero, cada barco se verá representado por el número que le corresponde (`barco1` se verá con el número `1`, `barco2` con el `2`, etc). Sírvete del método `estaEn` de la clase `Barco` para validar cuando mostrar un barco o agua en una posición concreta.
  * `generarTablero()`: Se lanzará un proceso que finalizará cuando se coloquen **3 barcos válidos** en el tablero. Cada vez que se vaya a introducir la información de un barco, se podrá elegir si se quiere generar de manera automática o manual y después se mostrará la información del barco generado (mediante el método `toString`). **Tener en cuenta que:**
    * Si es **automática**, el proceso generará un barco válido empleando el constructor barco que no tiene parámetros.
    * Si se selecciona la opción **manual**, se deberá emplear el constructor con parámetros. En caso de haber introducido parámetros en la generación de un barco que den error (bien porque no encaja en el tablero, colisiona, etc. Todo esto lo valida el método `colocarBarco`), se mostrará un mensaje indicando que ha habido un error y que vuelva a intentarlo.
    * Si se selecciona un **modo incorrecto**, se deberá mostrar un mensaje de error indicando que no se ha seleccionado un modo correcto.
  * `haPerdido()`: Devuelve `true` si todos los barcos del tablero han sido hundidos (es decir, no les queda vidas) y en caso contrario, `false`.
  * `recibirDisparo(x, y)`: Analiza si un disparo impacta en algún barco del tablero y actualiza su estado. Sírvete de los métodos `estaEn` y `tocado` del objeto `Barco` para ello.

---

### 🛠️ 3. Clase Util
La clase `Util` proporciona constantes y métodos auxiliares para la configuración y funcionalidad del juego. Estará en el paquete `es.masanz.ut4.examen.util`.

* **📌 Atributos:**
  * `RESET`: `"\u001B[0m";`
  * `ROJO`: `"\u001B[31m";`
  * `VERDE`: `"\u001B[32m";`
  * `AMARILLO`: `"\u001B[33m";`
  * `AZUL`: `"\u001B[34m";`
  * `MAGENTA`: `"\u001B[35m";`
  * `CIAN`: `"\u001B[36m";`
  * `ALTURA_TABLERO`: Altura de los tableros.
  * `ANCHURA_TABLERO`: Anchura de los tableros.
  * `LONG_MAX_BARCO`: Longitud máxima que debe tener un barco.
  * `LONG_MIN_BARCO`: Longitud mínima que debe tener un barco.
  * `VIDAS_BARCO`: Vidas con las que comienza un barco.

* **⚙️ Métodos:**
  * `random(desde, hasta)`: Genera un número aleatorio entre los valores indicados. Este método es **OPCIONAL** y no aportará nota, pero os ayudará.

---

### 🚀 4. Clase Main
La clase `Main` contiene el método principal que ejecuta la lógica del juego hundir la flota. Básicamente se introducirán manual o automáticamente la distribución de los barcos, depende del jugador, pero después el juego se realizará de manera automática, disparando de manera aleatoria en cada tablero hasta que un jugador gane la partida. Estará en el paquete `es.masanz.ut4.examen.app`.

* **▶️ Método principal:**
  * Inicializa dos tableros (uno por jugador) con las dimensiones indicadas en las constantes y los nombres de jugador que prefieras.
  * Genera ambos tableros (`generarTablero`) y muestra los tableros (`mostrarTablero`) una vez que se han colocado todos los barcos en ambos tableros. **No habrá que mostrar el tablero más veces**, únicamente en este punto.
  * Alterna turnos entre los dos jugadores, realizando disparos aleatorios hasta que uno de ellos pierda. **CUIDADO**, en cada turno únicamente dispara **UN JUGADOR**. Deberás seleccionar de manera aleatoria el jugador inicial.
  * Declara el ganador al finalizar la partida y la cantidad total de turnos que han transcurrido.

---

## 📊 Rúbrica y Penalizaciones

### ✅ Criterios de Evaluación

| Clase | Criterio | Puntuación | RAs |
| :--- | :--- | :---: | :---: |
| **Barco (1.6)** | Paquete correcto | **0.1** | RA4 |
| | Atributos | **0.1** | RA4 |
| | Constructor con parámetros | **0.25** | RA4 |
| | Constructor sin parámetros | **0.35** | RA4 |
| | `estaEn()` | **0.4** | RA3, RA4 |
| | `tocado()` | **0.2** | RA3, RA4 |
| | `hundido()` | **0.1** | RA3, RA4 |
| | `toString()` | **0.1** | RA4 |
| **Tablero (6.1)** | Paquete correcto | **0.1** | |
| | Atributos | **0.1** | |
| | Constructor | **0.2** | |
| | `sePuedeColocar()` | **0.3** | |
| | `hayColision()` | **0.7** | |
| | `colocarBarco()` | **1.0** | |
| | `mostrarTablero()` | **1.4** | |
| | `generarTablero()` | **1.4** | |
| | `haPerdido()` | **0.3** | |
| | `recibirDisparo()` | **0.6** | |
| **Util (0.7)** | Paquete correcto | **0.1** | |
| | Atributos | **0.6** | |
| **Main (1.6)** | Paquete correcto | **0.1** | |
| | Inicialización, generación y visualización de tableros | **0.6** | |
| | Simulación de turnos | **0.7** | |
| | Resultado final | **0.2** | |

### ⚠️ Penalizaciones

| Error | Puntuación |
| :--- | :--- |
| Errores con las mayúsculas y minúsculas, camelCase, etc. | **-0.2** por cada error hasta un máximo de 2 puntos. |
| Tipo o visibilidad de variable o método incorrecto | **-0.2** por cada error hasta un máximo de 2 puntos. |
| Cada `this.` olvidado | **-0.2** por cada `this.` hasta un máximo de 2 puntos. |
| Creación de variables o métodos no indicados | **-5 puntos.** |
| El código no compila | **-5 puntos.** |

---

## 💻 Ejemplo de ejecución

### ⚙️ Configuración de barcos (Javier y Enemigo)

```ansi
TABLERO DE DIMENSIONES: [12,6] de [Javier]
INTRODUCE DATOS PARA EL BARCO 1
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] X

[31mMODO INCORRECTO SELECCIONADO[0m

TABLERO DE DIMENSIONES: [12,6] de [Javier]
INTRODUCE DATOS PARA EL BARCO 1
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] A
[33m[4,5] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m

TABLERO DE DIMENSIONES: [12,6] de [Javier]
INTRODUCE DATOS PARA EL BARCO 2
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] M
La coordenada x: [0, 12): 0
La coordenada y: [0, 6): 1
¿Lo colocas en vertical? [true/false] true
La longitud: [1, 5] 2
Color del barco: [R=Rojo, V=Verde, A=Amarillo, M=Magenta, C=Cian] V
[32m[0,1] en VERTICAL MIDE 2 y tiene 3 VIDAS.[0m

TABLERO DE DIMENSIONES: [12,6] de [Javier]
INTRODUCE DATOS PARA EL BARCO 3
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] A
[32m[2,0] en VERTICAL MIDE 2 y tiene 3 VIDAS.[0m

TABLERO DE DIMENSIONES: [12,6] de [Enemigo]
INTRODUCE DATOS PARA EL BARCO 1
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] J

[31mMODO INCORRECTO SELECCIONADO[0m

TABLERO DE DIMENSIONES: [12,6] de [Enemigo]
INTRODUCE DATOS PARA EL BARCO 1
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] M
La coordenada x: [0, 12): 1
La coordenada y: [0, 6): 1
¿Lo colocas en vertical? [true/false] false
La longitud: [1, 5] 2
Color del barco: [R=Rojo, V=Verde, A=Amarillo, M=Magenta, C=Cian] C
[36m[1,1] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m

TABLERO DE DIMENSIONES: [12,6] de [Enemigo]
INTRODUCE DATOS PARA EL BARCO 2
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] A
[32m[5,0] en VERTICAL MIDE 1 y tiene 3 VIDAS.[0m

TABLERO DE DIMENSIONES: [12,6] de [Enemigo]
INTRODUCE DATOS PARA EL BARCO 3
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] M
La coordenada x: [0, 12): 5
La coordenada y: [0, 6): 0
¿Lo colocas en vertical? [true/false] true
La longitud: [1, 5] 1
Color del barco: [R=Rojo, V=Verde, A=Amarillo, M=Magenta, C=Cian] R

[31mDATOS INCORRECTOS, INTRODUCE UNOS NUEVOS[0m

TABLERO DE DIMENSIONES: [12,6] de [Enemigo]
INTRODUCE DATOS PARA EL BARCO 3
¿MODO MANUAL O AUTOMATICO? [M=Manual, A=Automatico] A
[32m[2,4] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m
```

### 🗺️ Visualización de tableros

```ansi
*************************************
*        TABLERO DE Javier          *
*************************************

BARCO [1]: [33m[4,5] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m
BARCO [2]: [32m[0,1] en VERTICAL MIDE 2 y tiene 3 VIDAS.[0m
BARCO [3]: [32m[2,0] en VERTICAL MIDE 2 y tiene 3 VIDAS.[0m

[34m[*][*][32m[3][34m[*][*][*][*][*][*][*][*][*][0m
[32m[2][34m[*][32m[3][34m[*][*][*][*][*][*][*][*][*][0m
[32m[2][34m[*][*][*][*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][33m[1][1][34m[*][*][*][*][*][*][0m

*************************************
*        TABLERO DE Enemigo         *
*************************************

BARCO [1]: [36m[1,1] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m
BARCO [2]: [32m[5,0] en VERTICAL MIDE 1 y tiene 3 VIDAS.[0m
BARCO [3]: [32m[2,4] en HORIZONTAL MIDE 2 y tiene 3 VIDAS.[0m

[34m[*][*][*][*][*][32m[2][34m[*][*][*][*][*][*][0m
[34m[*][36m[1][1][34m[*][*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][*][*][*][*][*][*][*][*][0m
[34m[*][*][32m[3][3][34m[*][*][*][*][*][*][*][*][0m
[34m[*][*][*][*][*][*][*][*][*][*][*][*][0m
```

### 💥 Turnos y resultado final

```ansi
EL BARCO [3] DE Javier HA SIDO TOCADO...
EL BARCO [3] DE Javier HA SIDO TOCADO...
EL BARCO [3] DE Enemigo HA SIDO TOCADO...
EL BARCO [1] DE Enemigo HA SIDO TOCADO...
EL BARCO [1] DE Javier HA SIDO TOCADO...
EL BARCO [2] DE Javier HA SIDO TOCADO...
EL BARCO [1] DE Enemigo HA SIDO TOCADO...
EL BARCO [1] DE Javier HA SIDO TOCADO...
EL BARCO [3] DE Enemigo HA SIDO TOCADO...
EL BARCO [2] DE Javier HA SIDO TOCADO...
EL BARCO [3] DE Javier HA SIDO TOCADO...
[35m¡Y HUNDIDO![0m
EL BARCO [2] DE Enemigo HA SIDO TOCADO...
EL BARCO [1] DE Javier HA SIDO TOCADO...
[35m¡Y HUNDIDO![0m
EL BARCO [3] DE Enemigo HA SIDO TOCADO...
[35m¡Y HUNDIDO![0m
EL BARCO [2] DE Javier HA SIDO TOCADO...
[35m¡Y HUNDIDO![0m

El ganador ha sido: [Enemigo] en [170] turnos.
```
