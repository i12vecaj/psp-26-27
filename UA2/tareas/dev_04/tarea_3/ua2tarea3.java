// Cuenta los caracteres de los ficheros pasados por argumentos: primero en secuencial y luego con un hilo por fichero
// Diferencia: con hilos los ficheros se leen a la vez, asi que tarda menos cuantos mas ficheros y mas grandes sean

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ua2tarea3 {

    // Lee el fichero caracter a caracter y devuelve cuantos tiene (-1 si hay error)
    static long contarCaracteres(String fichero) {
        long caracteres = 0;
        try (FileReader lector = new FileReader(fichero, StandardCharsets.UTF_8)) {
            while (lector.read() != -1) {
                caracteres++;
            }
        } catch (IOException e) {
            System.out.println("Error: no se puede leer " + fichero + " (" + e.getMessage() + ")");
            return -1;
        }
        return caracteres;
    }

    // FR2: cada hilo cuenta un fichero
    static class HiloContador extends Thread {
        private final String fichero;

        HiloContador(String fichero) {
            super(fichero);
            this.fichero = fichero;
        }

        @Override
        public void run() {
            long caracteres = contarCaracteres(fichero);
            if (caracteres >= 0) {
                System.out.println("  " + fichero + ": " + caracteres + " caracteres");
            }
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Error: indica al menos un fichero. Uso: java ua2tarea3 fichero1.txt fichero2.txt ...");
            return;
        }

        // FR1: secuencial, un fichero detras de otro
        System.out.println("Secuencial:");
        long tComienzo = System.currentTimeMillis();
        for (String fichero : args) {
            long caracteres = contarCaracteres(fichero);
            if (caracteres >= 0) {
                System.out.println("  " + fichero + ": " + caracteres + " caracteres");
            }
        }
        long tSecuencial = System.currentTimeMillis() - tComienzo;

        // FR2: concurrente, un hilo por fichero
        System.out.println("Concurrente:");
        tComienzo = System.currentTimeMillis();
        HiloContador[] hilos = new HiloContador[args.length];
        for (int i = 0; i < args.length; i++) {
            hilos[i] = new HiloContador(args[i]);
            hilos[i].start();
        }
        try {
            for (HiloContador hilo : hilos) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            System.out.println("Error: main interrumpido esperando a los hilos");
        }
        long tConcurrente = System.currentTimeMillis() - tComienzo;

        // FR3: comparacion de tiempos
        System.out.println("Tiempo secuencial: " + tSecuencial + " ms");
        System.out.println("Tiempo concurrente: " + tConcurrente + " ms");
    }
}
