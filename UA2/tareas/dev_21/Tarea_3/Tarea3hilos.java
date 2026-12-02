import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Tarea3hilos {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Uso correcto: java Tarea3Hilos <fichero1.txt> <fichero2.txt> ...");
            return;
        }

        System.out.println("--- EJECUCIÓN SECUENCIAL (FR1) ---");
        long t_comienzo = System.currentTimeMillis();
        
        for (String arg : args) {
            try {
                File fichero = new File(arg);
                if (!fichero.exists() || !fichero.isFile()) {
                    System.err.println("Error: El fichero no existe: " + arg);
                    continue;
                }
                String contenido = new String(Files.readAllBytes(Paths.get(arg)));
                System.out.println("Fichero: " + fichero.getName() + " | Caracteres: " + contenido.length());
            } catch (IOException e) {
                System.err.println("Error de E/S: " + e.getMessage());
            }
        }
        
        long t_fin = System.currentTimeMillis();
        long t_total_secuencial = t_fin - t_comienzo;
        System.out.println("Tiempo total secuencial: " + t_total_secuencial + " ms\n");

        System.out.println("--- EJECUCIÓN CONCURRENTE (FR2) ---");
        t_comienzo = System.currentTimeMillis();

        Thread[] hilos = new Thread[args.length];
        TareaContador[] tareas = new TareaContador[args.length];

        for (int i = 0; i < args.length; i++) {
            tareas[i] = new TareaContador(args[i]);
            hilos[i] = new Thread(tareas[i], "HILO-" + (i + 1));
            hilos[i].start();
        }

        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.err.println("Error: Hilo interrumpido: " + e.getMessage());
            }
        }

        t_fin = System.currentTimeMillis();
        long t_total_concurrente = t_fin - t_comienzo;
        System.out.println("Tiempo total concurrente: " + t_total_concurrente + " ms\n");

        System.out.println("--- COMPARATIVA (FR3) ---");
        System.out.println("Secuencial: " + t_total_secuencial + " ms");
        System.out.println("Concurrente: " + t_total_concurrente + " ms");
    }
}