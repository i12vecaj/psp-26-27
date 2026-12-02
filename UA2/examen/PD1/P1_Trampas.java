package pd1;

import java.util.Objects;

/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;
    private Object objeto = new Object();

    public void registrarCaida() {
        synchronized (objeto) {
            caidas++;
        }
    }

    public int getCaidas() {
        return caidas;
    }
}

class Trampa implements Runnable{
    private final Contador contador;

    Trampa(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contador.registrarCaida();
        }
    }
}

public class P1_Trampas {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();
        for (int i = 0; i < 5; i++) {
            Trampa hilo = new Trampa(contador);
            hilo.run();

            // a) Para solventar el problema tenemos que dormir al hilo de turno para que termine de contar
            //    y de paso al siguiente evitando asi duplicidad.
            // b) No se garantiza porque siempre pueden ocurrir errores pero en la gran mayoria de los casos
            //    si vamos a obtener 5000, porque sleep obliga al hilo a dormir, dando tiempo para que el contador
            //    se complete y salte al siguiente hilo.
            // c) Corregido
            // d) Implementado
            Thread.sleep(100);
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
