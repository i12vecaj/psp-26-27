package PartePracticaEx;


/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;

    public synchronized void registrarCaida() {
        caidas++;
    }

    public synchronized int getCaidas() {
        return caidas;
    }
}

class Trampa implements Runnable {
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
        Thread[] trampas = new Thread[5];

        for (int i = 0; i < trampas.length; i++) {
            trampas[i] = new Thread(new Trampa(contador));
            trampas[i].start();
        }

        for (Thread trampa : trampas) {
            trampa.join();
        }

        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
