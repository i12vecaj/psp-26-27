*************************************************
Ambientación:
*************************************************
El examen está basado en el videojuego Córdoba: Código Salvaje, el proyecto de plataformas 2D en Java de vuestros 
compañeros. Coco, un cocodrilo cordobés, recorre la ribera del Guadalquivir y la Mezquita-Catedral. 
El jugador abre una consola de código y reprograma tres variables físicas (gravedad, velocidad y fuerzaSalto). 
El ranking guarda por partida el tiempo, las CAÍDAS (veces que Coco cae o se pincha) y las COMPILACIONES 
(veces que se aplican cambios en la consola). En el examen imaginamos que partes del juego se ejecutan en hilos 
distintos.

*************************************************
PARTE I · TEORÍA (4 puntos)
*************************************************
A. Preguntas cortas (2,4 puntos)
Responde de forma breve, en una o dos líneas. Cada pregunta vale 0,2 puntos.

1.  ¿Qué diferencia hay entre llamar a start() y llamar a run() sobre un hilo?
        Start crea el hilo y lo ejecuta, mientras que run directamente lo lanza.

2.  ¿Qué ocurre si se llama a start() por segunda vez sobre un hilo que ya ha terminado?
        Una vez un hilo ha terminado ese hilo muere para siempre y no se vuelve a iniciar el mismo

3.  ¿Entre qué valores se mueve la prioridad de un hilo en Java y cuál es la máxima? ¿Garantiza la prioridad el orden de ejecución?
        Se mueven entre 1 y 10 de prioridad y no garantiza el orden

4.  ¿Libera el monitor Thread.sleep() cuando se ejecuta dentro de un bloque synchronized? ¿Y wait()?
        Si sleep si lo libera, wait no.

5.  ¿Qué monitor adquiere un método de instancia synchronized? ¿Y un método static synchronized?
        Un metodo static synchronized lo adquire cuando quieres que solo pase un hilo a la vez 

6.  Dos hilos llaman a métodos synchronized de dos objetos distintos de la misma clase. ¿Se bloquean entre sí? Explica por qué.
        No, porque al ser dos objetos totalmente distintos cada uno tiene una clave 

7.  Dos hilos usan el mismo objeto: uno llama a un método synchronized y el otro a un método sin synchronized. ¿Se bloquean? Explica por qué.
        no, porque son monitores diferentes

8.  ¿Cuál es la forma correcta de pedir que un hilo se detenga?
        interrupted

9.  ¿Para qué sirve join() y qué excepción obliga a tratar?
    .join() Sirve para esperar un hilo a otro y que no se pisen

10.  ¿Qué diferencia hay entre isInterrupted() y Thread.interrupted()?
    el Thread.interrupted() interrumpe el hilo y el isInterrupted pregunta si el hilo ha sido interrumpido

11.  ¿Desde qué parte del código se pueden invocar wait() y notify()?
    

12.  ¿Qué es una sección crítica?
    cuando varios hilos quieren acceder a un recurso a la vez y puede dar errores al acceder todos

*************************************************
B. Estados de un hilo (0,4 puntos)
*************************************************
Indica el estado (Thread.State) en que se encuentra un hilo en cada caso. Cada apartado vale 0,1 puntos.
a) Hilo creado con new Thread(...) al que aún no se ha llamado a start().  New
b) Hilo que está ejecutando Thread.sleep(300). sleep
c) Hilo que espera para entrar en un bloque synchronized ocupado por otro hilo. runeable
d) Hilo cuyo método run() ya ha terminado. deat
*************************************************
C. Preguntas de razonamiento (1,2 puntos)
*************************************************
C1. (0,6 puntos) Dos hilos suman a la vez con caidas++ en el contador de CAÍDAS del ranking. Explica qué es una 
condición de carrera, por qué caidas++ puede perder incrementos y qué mecanismo de Java lo evita.



C2. (0,6 puntos) Explica cómo se detiene correctamente un hilo y por qué no se usa stop(). 
¿Qué problema aparece si se captura InterruptedException y no se vuelve a marcar la interrupción?

    