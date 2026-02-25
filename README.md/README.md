\# Simulación Spotify - Cola FIFO



\## Descripción



Proyecto que implementa una simulación de reproductor de música usando una estructura de datos Cola (FIFO) desarrollada desde cero en Java con Maven.





\## Estructura

```

umg.edu.gt.data-structure.queue/

├── queue/                 # Librería de la Cola

├── queueHandler/          # Aplicación principal

├── Evidencias/            # Capturas de pantalla

└── README.md

```



\## Compilar y Ejecutar



\### 1. Compilar la librería

```bash

cd queue

mvn clean install

```



\### 2. Compilar el handler

```bash

cd queueHandler

mvn clean package

```



\### 3. Ejecutar

```bash

java -jar queueHandler/target/queueHandler-0.0.1-SNAPSHOT-jar-with-dependencies.jar

```



\## Cola FIFO Implementada



La clase `QueueImpl<T>` tiene:



\- \*\*head y tail:\*\* Referencias a los extremos de la cola

\- \*\*size:\*\* Cantidad de elementos



Métodos:

\- `enqueue(T)` - Agrega al final (O(1))

\- `dequeue()` - Elimina del frente (O(1))

\- `peek()` - Ver el primero

\- `isEmpty()` - ¿Está vacía?

\- `size()` - Cantidad de elementos



No usa Queue, LinkedList ni ArrayDeque del JDK.



\## Clase Song



Contiene:

\- title (nombre de la canción)

\- artist (artista)

\- duration (duración en segundos, 5-30)

\- priority (1 = alta, 2 = normal)



\## Reproducción



Se simula segundo a segundo con `Thread.sleep(1000)`.



Ejemplo de salida:

```

\[LOG] Starting playlist...

\[LOG] Now playing: Anti-Hero - Taylor Swift (7s)

\[LOG] Playing: Anti-Hero | \[####-----] 1s / 7s

\[LOG] Playing: Anti-Hero | \[########] 7s / 7s

\[LOG] Finished: Anti-Hero

```



\## Sistema de Prioridad



Usa dos colas internas:

\- Cola de prioridad 1 (alta)

\- Cola de prioridad 2 (normal)



Primero reproduce todas las canciones de prioridad 1, luego las de prioridad 2.



Dentro de cada cola se respeta FIFO.



\## Funcionalidades Implementadas



1\. \*\*skip()\*\* - Salta la canción actual

2\. \*\*addNext()\*\* - Agrega una canción al frente

3\. \*\*Historial\*\* - Registro de canciones reproducidas

4\. \*\*Barra de progreso\*\* - Muestra avance visualmente



\## Estadísticas



Al terminar muestra:

```

\[LOG] STATS | Canciones reproducidas: 7

\[LOG] STATS | Tiempo total acumulado: 79s

```



\## Dependencias



\*\*queue:\*\* Sin dependencias, solo JDK



\*\*queueHandler:\*\* 

\- Librería queue

\- Log4j para logs



\## Evidencias



En la carpeta `Evidencias/` están:

\- Compilación de la librería

\- Compilación del handler

\- Ejecución del programa

\- Sistema de prioridad funcionando

\- Reproducción completa

