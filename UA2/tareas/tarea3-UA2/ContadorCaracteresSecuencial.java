import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ContadorCaracteresSecuencial {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Uso: java ComparadorContadorCaracteres <fichero1.txt> <fichero2.txt> ...");
            return;
        }

        long t_comienzo, t_fin;

        System.out.println("EJECUCIÓN SECUENCIAL");
        t_comienzo = System.currentTimeMillis();
        ejecutarSecuencial(args);
        t_fin = System.currentTimeMillis();
        long t_totalSecuencial = t_fin - t_comienzo;

        System.out.println("EJECUCIÓN CONCURRENTE");
        t_comienzo = System.currentTimeMillis();
        ejecutarConcurrente(args);
        t_fin = System.currentTimeMillis();
        long t_totalConcurrente = t_fin - t_comienzo;


        System.out.println("COMPARATIVA DE TIEMPOS");
        System.out.println("Tiempo total secuencial:  " + t_totalSecuencial + " ms");
        System.out.println("Tiempo total concurrente: " + t_totalConcurrente + " ms");

        long diferencia = Math.abs(t_totalSecuencial - t_totalConcurrente);
        if (t_totalConcurrente < t_totalSecuencial) {
            System.out.println("La ejecución concurrente ha sido " + diferencia + " ms más rápida.");
        } else if (t_totalSecuencial < t_totalConcurrente) {
            System.out.println("La ejecución secuencial ha sido " + diferencia + " ms más rápida.");
        } else {
            System.out.println("Ambas ejecuciones han tardado el mismo tiempo.");
        }
    }

    private static void ejecutarSecuencial(String[] args) {
        for (String nombreFichero : args) {
            File fichero = resolverFichero(nombreFichero);
            if (!fichero.exists() || !fichero.isFile()) {
                System.err.println("Error: No se encontró el fichero '" + nombreFichero + "'");
                continue;
            }
            try {
                long total = contarCaracteres(fichero);
                System.out.println("Fichero: " + fichero.getName() + " -> " + total + " caracteres.");
            } catch (IOException e) {
                System.err.println("Error al leer '" + fichero.getName() + "': " + e.getMessage());
            }
        }
    }

    private static void ejecutarConcurrente(String[] args) {
        List<HiloContador> hilos = new ArrayList<>();

        for (String nombreFichero : args) {
            HiloContador hilo = new HiloContador(nombreFichero);
            hilos.add(hilo);
            hilo.start();
        }

        for (HiloContador hilo : hilos) {
            try {
                hilo.join();
                if (hilo.getError() != null) {
                    System.err.println(hilo.getError());
                } else {
                    System.out.println("Fichero: " + hilo.getNombreFichero() + " -> " + hilo.getTotalCaracteres() + " caracteres.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Interrupción esperando a '" + hilo.getNombreFichero() + "'.");
            }
        }
    }

    private static File resolverFichero(String nombreFichero) {
        File fichero = new File(nombreFichero);
        if (!fichero.exists()) {
            fichero = new File("src", nombreFichero);
        }
        return fichero;
    }

    private static long contarCaracteres(File fichero) throws IOException {
        long contador = 0;
        char[] buffer = new char[8192];

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(fichero), StandardCharsets.UTF_8))) {
            int leidos;
            while ((leidos = br.read(buffer)) != -1) {
                contador += leidos;
            }
        }
        return contador;
    }

    private static class HiloContador extends Thread {
        private final String nombreFichero;
        private long totalCaracteres;
        private String error;

        public HiloContador(String nombreFichero) {
            this.nombreFichero = nombreFichero;
        }

        @Override
        public void run() {
            File fichero = resolverFichero(nombreFichero);
            if (!fichero.exists() || !fichero.isFile()) {
                this.error = "Error: No se encontró el fichero '" + nombreFichero + "'";
                return;
            }
            try {
                this.totalCaracteres = contarCaracteres(fichero);
            } catch (IOException e) {
                this.error = "Error al leer '" + fichero.getName() + "': " + e.getMessage();
            }
        }

        public String getNombreFichero() {
            return nombreFichero;
        }

        public long getTotalCaracteres() {
            return totalCaracteres;
        }

        public String getError() {
            return error;
        }
    }
}

/*
*Mientras que el primer apartado (secuencial) procesa los ficheros uno tras otro usando un único núcleo,
* el segundo (concurrente) crea un hilo por archivo para leerlos en paralelo aprovechando varios núcleos a la vez.
* Por ello, con un solo archivo pequeño el método secuencial puede ser igual o más rápido por el coste de crear hilos, pero al
* procesar varios ficheros grandes la versión concurrente reduce notablemente el tiempo total de ejecución.
*
* */