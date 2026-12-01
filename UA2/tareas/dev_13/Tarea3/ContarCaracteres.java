import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ContarCaracteres {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Error: No se han proporcionado archivos de texto como argumentos.");
            return;
        }

        System.out.println(" EJECUCIÓN SECUENCIAL ");
        long inicioSec = System.currentTimeMillis();
        for (String rutaFichero : args) {
            long caracteres = contarCaracteresFichero(rutaFichero);
            if (caracteres != -1) {
                System.out.println("Archivo: " + rutaFichero + " -> Caracteres: " + caracteres);
            }
        }
        long finSec = System.currentTimeMillis();
        long tiempoSec = finSec - inicioSec;
        System.out.println("Tiempo total ejecucion secuencial: " + tiempoSec + " ms\n");

        System.out.println(" EJECUCIÓN CONCURRENTE ");
        long inicioConc = System.currentTimeMillis();
        Thread[] hilos = new Thread[args.length];

        for (int i = 0; i < args.length; i++) {
            String rutaFichero = args[i];
            hilos[i] = new Thread(() -> {
                long caracteres = contarCaracteresFichero(rutaFichero);
                if (caracteres != -1) {
                    System.out.println("Hilo [" + Thread.currentThread().getName() + "] -> Archivo: " + rutaFichero + " -> Caracteres: " + caracteres);
                }
            });
            hilos[i].start();
        }

        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                System.err.println("Error: El hilo principal fue interrumpido durante la espera.");
                Thread.currentThread().interrupt();
            }
        }

        long finConc = System.currentTimeMillis();
        long tiempoConc = finConc - inicioConc;
        System.out.println("Tiempo total ejecucion concurrente: " + tiempoConc + " ms\n");

        System.out.println(" COMPARATIVA DE TIEMPOS ");
        System.out.println("Tiempo Secuencial: " + tiempoSec + " ms");
        System.out.println("Tiempo Concurrente: " + tiempoConc + " ms");
        System.out.println("Diferencia: " + (tiempoSec - tiempoConc) + " ms de ahorro con hilos.");
    }

    private static long contarCaracteresFichero(String rutaFichero) {
        File fichero = new File(rutaFichero);

        if (!fichero.exists()) {
            System.err.println("Error: El archivo '" + rutaFichero + "' no existe.");
            return -1;
        }

        if (!fichero.isFile()) {
            System.err.println("Error: La ruta '" + rutaFichero + "' no corresponde a un archivo valido.");
            return -1;
        }

        long contador = 0;
        try (FileReader fr = new FileReader(fichero)) {
            while (fr.read() != -1) {
                contador++;
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo '" + rutaFichero + "': " + e.getMessage());
            return -1;
        }

        return contador;
    }
}