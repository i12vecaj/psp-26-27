/**
 * P1 (enunciado): las trampas del nivel suman caídas en un contador compartido.
 */

class Contador {
    private static final Object CERROJO = new Object();
    private int caidas = 0;

    public void registrarCaida() {
        synchronized (CERROJO) {
            caidas++;
        }
    }

    public int getCaidas() {
        return caidas;
    }
}
/**
class Trampa extends Thread {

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
    */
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
        for (int i = 0; i < 5; i++) {
            Thread trampa = new Thread(new Trampa(contador));
            trampa.start();

            try {
                trampa.join();
            } catch (InterruptedException e) {

                System.out.println("Se interrumpió la espera del hilo");
            }


        }

        System.out.println("Caídas totales: " + contador.getCaidas());


    }
}
