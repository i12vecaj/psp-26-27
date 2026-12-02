package ejer1;

class Contador {
    private int caidas = 0;

    public void registrarCaida() {
        synchronized (this) {
            caidas++;
        }
    }
    public synchronized int getCaidas() {
        return caidas;
    }
}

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
public class P1_Trampas {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();
        Thread[] hilos = new Thread[5];
        for (int i = 0; i <5; i++) {
            hilos[i] = new Thread(new Trampa(contador));
            hilos[i].start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
