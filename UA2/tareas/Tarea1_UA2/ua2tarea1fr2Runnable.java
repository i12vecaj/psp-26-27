public class ua2tarea1fr2runnable {

    private static final int NUM_HILOS = 5;
    private static final int INCREMENTOS = 1000;

    /** Recurso compartido: el propio objeto actua como cerrojo. */
    private static class Contador {
        private int valor = 0;

        synchronized void incrementar() {
            valor++;
        }

        synchronized int getValor() {
            return valor;
        }
    }

    /** Tarea definida implementando Runnable. */
    private static class Tarea implements Runnable {
        private final Contador contador;

        Tarea(Contador contador) {
            this.contador = contador;
        }

        @Override
        public void run() {
            for (int i = 0; i < INCREMENTOS; i++) {
                contador.incrementar();
            }
            System.out.println(Thread.currentThread().getName() + " ha terminado");
        }
    }

    public static void main(String[] args) {
        Contador contador = new Contador();   // el mismo para todos los hilos
        Thread[] hilos = new Thread[NUM_HILOS];
        Runnable tarea = new Tarea(contador);
        try {
            for (int i = 0; i < NUM_HILOS; i++) {
                hilos[i] = new Thread(tarea, "Hilo-" + (i + 1));
            }
            for (Thread hilo : hilos) {
                hilo.start();
            }
            for (Thread hilo : hilos) {
                hilo.join();
            }
            System.out.println("Valor esperado: " + (NUM_HILOS * INCREMENTOS));
            System.out.println("Valor obtenido: " + contador.getValor());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Error: se interrumpio la espera de los hilos.");
            System.exit(1);
        } catch (IllegalThreadStateException e) {
            System.err.println("Error: no se pudo arrancar un hilo: " + e.getMessage());
            System.exit(1);
        }
    }
}
