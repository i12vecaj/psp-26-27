public class ua2tarea1fr1 {

    private static final int NUM_HILOS = 5;
    private static final int INCREMENTOS = 1000;

    /** Variable compartida por todos los hilos. */
    private static int contador = 0;

    private static class Incrementador extends Thread {
        Incrementador(String nombre) {
            super(nombre);
        }

        @Override
        public void run() {
            for (int i = 0; i < INCREMENTOS; i++) {
                int valor = contador;   // 1. leer
                // Cede el procesador entre leer y escribir para que el fallo se vea.
                // El error existe igualmente sin esta linea, pero aparece pocas veces.
                Thread.yield();
                contador = valor + 1;   // 2 y 3. sumar y escribir
            }
            System.out.println(getName() + " ha terminado");
        }
    }

    public static void main(String[] args) {
        Thread[] hilos = new Thread[NUM_HILOS];
        try {
            for (int i = 0; i < NUM_HILOS; i++) {
                hilos[i] = new Incrementador("Hilo-" + (i + 1));
            }
            // Primero se arrancan todos y despues se espera a todos
            for (Thread hilo : hilos) {
                hilo.start();
            }
            for (Thread hilo : hilos) {
                hilo.join();
            }
            System.out.println("Valor esperado: " + (NUM_HILOS * INCREMENTOS));
            System.out.println("Valor obtenido: " + contador);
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
