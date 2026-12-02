import java.io.FileReader;
import java.io.IOException;

public class ua2tarea3 {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Indica al menos un fichero.");
            return;
        }

        long[] caracteres = new long[args.length];
        String[] errores = new String[args.length];

        // Leer los ficheros uno detrás de otro.
        long inicioSecuencial = System.currentTimeMillis();

        for (int i = 0; i < args.length; i++) {
            try {
                caracteres[i] = contarCaracteres(args[i]);
            } catch (IOException e) {
                errores[i] = e.getMessage();
            }
        }

        long finSecuencial = System.currentTimeMillis();

        System.out.println("Ejecución secuencial:");
        mostrarResultados(args, caracteres, errores);
        System.out.println("Tiempo: "
                + (finSecuencial - inicioSecuencial) + " ms");

        // Crear un hilo para cada fichero.
        ContadorFichero[] hilos = new ContadorFichero[args.length];
        long inicioConcurrente = System.currentTimeMillis();

        for (int i = 0; i < args.length; i++) {
            hilos[i] = new ContadorFichero(args[i]);
            hilos[i].start();
        }

        try {
            // Esperar a que terminen todos los hilos.
            for (int i = 0; i < hilos.length; i++) {
                hilos[i].join();
            }
        } catch (InterruptedException e) {
            System.out.println("Se interrumpió la espera de los hilos.");
            return;
        }

        long finConcurrente = System.currentTimeMillis();

        System.out.println();
        System.out.println("Ejecución concurrente:");

        for (int i = 0; i < hilos.length; i++) {
            if (hilos[i].getError() == null) {
                System.out.println(args[i] + ": "
                        + hilos[i].getCaracteres() + " caracteres");
            } else {
                System.out.println("Error al leer " + args[i]
                        + ": " + hilos[i].getError());
            }
        }

        System.out.println("Tiempo: "
                + (finConcurrente - inicioConcurrente) + " ms");

        // El tiempo puede variar según el equipo y el tamaño de los ficheros.
        // Crear hilos puede ayudar con ficheros grandes, pero también tiene un coste.
    }

    public static long contarCaracteres(String nombreFichero)
            throws IOException {
        long contador = 0;

        try (FileReader lector = new FileReader(nombreFichero)) {
            int caracter;

            while ((caracter = lector.read()) != -1) {
                contador++;
            }
        }

        return contador;
    }

    public static void mostrarResultados(
            String[] nombres, long[] caracteres, String[] errores) {
        for (int i = 0; i < nombres.length; i++) {
            if (errores[i] == null) {
                System.out.println(nombres[i] + ": "
                        + caracteres[i] + " caracteres");
            } else {
                System.out.println("Error al leer " + nombres[i]
                        + ": " + errores[i]);
            }
        }
    }

    static class ContadorFichero extends Thread {
        private String nombreFichero;
        private long caracteres;
        private String error;

        public ContadorFichero(String nombreFichero) {
            this.nombreFichero = nombreFichero;
        }

        public void run() {
            try {
                caracteres = contarCaracteres(nombreFichero);
            } catch (IOException e) {
                error = e.getMessage();
            }
        }

        public long getCaracteres() {
            return caracteres;
        }

        public String getError() {
            return error;
        }
    }
}