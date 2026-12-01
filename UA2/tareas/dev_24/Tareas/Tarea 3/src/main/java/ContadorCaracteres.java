import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ContadorCaracteres {

    public static void main(String[] args) {

        // Si no se pasa ningún fichero mostramos cómo se usa y salimos
        if (args.length == 0) {
            System.out.println("Error: no has indicado ningún fichero.");
            args = new String[]{"el_quijote.txt"};
        }

        long t_comienzo, t_fin;

        //  FR1: ejecución secuencial
        t_comienzo = System.currentTimeMillis();

        for (int i = 0; i < args.length; i++) {
            int caracteres = contarCaracteres(args[i]);
            if (caracteres != -1) {
                System.out.println(args[i] + ": " + caracteres + " caracteres");
            }
        }

        t_fin = System.currentTimeMillis();
        long t_secuencial = t_fin - t_comienzo;
        System.out.println("Tiempo secuencial: " + t_secuencial + " ms");

        // FR2: ejecución concurrente
        System.out.println();
        t_comienzo = System.currentTimeMillis();

        // Creamos un hilo por cada fichero y lo arrancamos
        HiloContador[] hilos = new HiloContador[args.length];
        for (int i = 0; i < args.length; i++) {
            hilos[i] = new HiloContador(args[i]);
            hilos[i].start();
        }

        // Esperamos a que terminen todos los hilos con join(), si no
        // el main terminaría antes y el tiempo medido no sería real
        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.out.println("Error: se ha interrumpido el hilo " + hilos[i].getName());
            }
        }

        t_fin = System.currentTimeMillis();
        long t_concurrente = t_fin - t_comienzo;
        System.out.println("Tiempo concurrente: " + t_concurrente + " ms");

        // ---------------- FR3: comparación ----------------
        System.out.println();
        System.out.println("---- Comparación ----");
        System.out.println("Secuencial:  " + t_secuencial + " ms");
        System.out.println("Concurrente: " + t_concurrente + " ms");

        if (t_concurrente < t_secuencial) {
            System.out.println("La ejecución concurrente ha sido más rápida.");
        } else if (t_concurrente > t_secuencial) {
            System.out.println("La ejecución secuencial ha sido más rápida.");
        } else {
            System.out.println("Las dos han tardado lo mismo.");
        }
    }

    public static int contarCaracteres(String nombreFichero) {
        int contador = 0;
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(nombreFichero));
            // read() devuelve -1 cuando llega al final del fichero
            while (br.read() != -1) {
                contador++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: no se encuentra el fichero " + nombreFichero);
            return -1;
        } catch (IOException e) {
            System.out.println("Error al leer el fichero " + nombreFichero + ": " + e.getMessage());
            return -1;
        } finally {
            // Cerramos el fichero pase lo que pase
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar el fichero " + nombreFichero);
            }
        }

        return contador;
    }
}