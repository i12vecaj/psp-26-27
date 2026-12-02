

class Contador {
    private int caidas = 0;

    public synchronized void registrarCaida() {
        caidas++;
    }

    public int getCaidas() {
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
    public static void main(String[] args) {
        Contador contador = new Contador();
        Thread[] hilos = new Thread[5];
        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(new Trampa(contador));
            hilos[i].start();
            for (Thread hilo : hilos) {
                try{
                    hilo.join();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}


//b) (0,5 puntos) Una vez corregido ese fallo, ¿se garantiza que siempre se imprima 5000? Justifica tu respuesta.
//- no garantiza 5000 solo con join()  çporque caidas++ no es atomico, y los hilos pueden pisarse