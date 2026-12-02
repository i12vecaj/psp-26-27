package UA2;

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

    public void join() {
    }
}

public class P1_Trampas {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        Trampa[] trampas = new Trampa[5];

        for (int i = 0; i < 5; i++) {
            trampas[i] = new Trampa(contador);
            trampas[i].run();
        }

        for (Trampa t : trampas) {
            t.join();
        }

        System.out.println("Caídas totales: " + contador.getCaidas());
    }

}
