// FR2 - Ejecución concurrente

// Hace lo mismo que el FR1 pero se crea un hilo para cada fichero.
// Primero se lanzan todos con start() para que cuenten a la vez y después
// con join() se espera a que acaben todos para parar el tiempo.
// Cada hilo saca su resultado cuando acaba, por eso no salen en el orden
// de los argumentos, sale antes el que acaba antes (el fichero más pequeño).
public class ContadorConcurrente {

    public static void main(String[] args) {
        long t_total = ejecutar(args);
        if (t_total >= 0) {
            System.out.println("Tiempo total (concurrente): " + t_total + " ms");
        }
    }

    // Crea un hilo por fichero, los lanza y espera a que acaben
    // devuelve el tiempo o -1 si ha habido algún problema
    public static long ejecutar(String[] ficheros) {
        if (ficheros.length == 0) {
            System.err.println("Error: no se ha indicado ningún fichero en los argumentos");
            return -1;
        }

        HiloContador[] hilos = new HiloContador[ficheros.length];
        for (int i = 0; i < ficheros.length; i++) {
            hilos[i] = new HiloContador(ficheros[i]);
        }

        long t_comienzo, t_fin;
        t_comienzo = System.currentTimeMillis();

        try {
            // Primero se lanzan todos los hilos
            for (HiloContador hilo : hilos) {
                hilo.start();
            }
            // Después se espera a que terminen todos
            for (HiloContador hilo : hilos) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Error: el programa se ha interrumpido mientras esperaba a los hilos");
            return -1;
        }

        t_fin = System.currentTimeMillis();
        return t_fin - t_comienzo;
    }
}
