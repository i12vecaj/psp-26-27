package clasedos.actividadclasedos.actividad3;

/** FR3: El tiempo anterior estimaba los 50ms, este pasa de 60ms a 49 y mueve el mismo intervalo.
 * Las diferencias entre el primer apartado y el segundo es simple, ahora el contador se ejecuta internamente dentro de un hilo.
 */

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ContadorCaracteresConcurrente {

    public static void main(String[] args) {
        // Validamos si se entregan ficheros
        if (args.length == 0) {
            System.out.println("No se han proporcionado ficheros por argumentos.");
            return;
        }

        // Generamos el long y creamos un array para ejecutar los hilos
        long inicio = System.currentTimeMillis();
        List<ContadorHilo> hilos = new ArrayList<>();

        // Validamos en un for extendido la ruta de los path
        for (String ruta : args) {
            File fichero = new File(ruta);

            if (!fichero.exists() || !fichero.isFile()) {
                System.out.println("El fichero no existe: " + ruta);
                continue;
            }

            ContadorHilo hilo = new ContadorHilo(fichero);
            hilos.add(hilo);
            hilo.start();
        }

        // Hacemos otro for extendido para validar el inicio de cada hilo
        for (ContadorHilo hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo total: " + (fin - inicio) + " ms");
    }

    // La clase que extiende de Thread para crear los hilos
    private static class ContadorHilo extends Thread {
        private final File fichero;
        public ContadorHilo(File fichero) {
            this.fichero = fichero;
        }

        @Override
        public void run() {
            long contador = 0;
            try (FileReader fr = new FileReader(fichero)) {
                while (fr.read() != -1) {
                    contador++;
                }
                System.out.println("Fichero: " + fichero.getName() + " -> " + contador + " caracteres. [" + getName() + "]");
            } catch (IOException e) {
                System.out.println("Error al leer el fichero " + fichero.getName() + ": " + e.getMessage());
            }
        }
    }
}