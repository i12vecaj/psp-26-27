
public class Main {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("No se ha indicado ningún fichero.");
            System.out.println("Uso: java ua2tarea3 fichero1.txt fichero2.txt ...");
            return;
        }
        long tiempoSecuencial = ejecutarSecuencial(args);
        long tiempoConcurrente = ejecutarConcurrente(args);
        compararTiempos(tiempoSecuencial, tiempoConcurrente);
    }


    static long ejecutarSecuencial(String[] ficheros) {
        System.out.println("Versión Secuencial");

        long inicio = System.currentTimeMillis();

        for (String fichero : ficheros) {
            long caracteres = Contador.contar(fichero);
            Contador.mostrarResultado("main", fichero, caracteres);
        }

        long fin = System.currentTimeMillis();
        long tiempoTotal = fin - inicio;

        System.out.println("Tiempo secuencial: " + tiempoTotal + " ms");
        System.out.println();
        return tiempoTotal;
    }

    static long ejecutarConcurrente(String[] ficheros) {
        System.out.println("Versión Concurrente");
        Hilo[] hilos = new Hilo[ficheros.length];

        long inicio = System.currentTimeMillis();
        for (int i = 0; i < ficheros.length; i++) {
            String nombreHilo = "Hilo-" + (i + 1);
            hilos[i] = new Hilo(nombreHilo, ficheros[i]);
            hilos[i].start();
        }

        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.out.println("main ha sido interrumpido mientras esperaba.");
                Thread.currentThread().interrupt();
            }
        }

        long fin = System.currentTimeMillis();
        long tiempoTotal = fin - inicio;

        for (int i = 0; i < hilos.length; i++) {
            Contador.mostrarResultado(hilos[i].getName(), hilos[i].getFichero(), hilos[i].getResultado());
        }

        System.out.println("Tiempo concurrente: " + tiempoTotal + " ms");
        System.out.println();
        return tiempoTotal;
    }

    static void compararTiempos(long tiempoSecuencial, long tiempoConcurrente) {
        System.out.println("Comparación");
        System.out.println("Secuencial:  " + tiempoSecuencial + " ms");
        System.out.println("Concurrente: " + tiempoConcurrente + " ms");

        if (tiempoConcurrente < tiempoSecuencial) {
            long diferencia = tiempoSecuencial - tiempoConcurrente;
            System.out.println("La versión con hilos ha sido " + diferencia + " ms más rápida.");
        } else if (tiempoConcurrente > tiempoSecuencial) {
            long diferencia = tiempoConcurrente - tiempoSecuencial;
            System.out.println("La versión con hilos ha sido " + diferencia + " ms más lenta.");
        } else {
            System.out.println("Las dos versiones han tardado lo mismo.");
        }
    }
}