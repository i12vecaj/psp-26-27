/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;

    // c) synchronized para que no se pierdan caidas
    public synchronized void registrarCaida() {
        caidas++;
    }

    public synchronized int getCaidas() {
        return caidas;
    }
}

// d) ahora con Runnable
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
    public static void main(String[] args) {
        Contador contador = new Contador();
        Thread[] trampas = new Thread[5];

        // lanzo todas
        for (int i = 0; i < 5; i++) {
            trampas[i] = new Thread(new Trampa(contador));
            trampas[i].start();
        }

        // a) espero a todas antes de imprimir
        try {
            for (int i = 0; i < 5; i++) {
                trampas[i].join();
            }
        } catch (InterruptedException e) {
            System.out.println("main interrumpido");
            Thread.currentThread().interrupt();
        }

        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
