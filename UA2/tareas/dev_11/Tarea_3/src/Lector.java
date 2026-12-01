import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * - El main recibe los nombres de los ficheros en args.
 * - Comprueba cada fichero (que exista, que no sea una carpeta y que se pueda leer).
 * - Por cada fichero válido crea un hilo Lector y lo lanza con start().
 * - Cada hilo lee su fichero carácter a carácter con FileReader.read()
 * hasta que devuelve -1 (fin de fichero) y muestra el total.
 * - El main espera a todos los hilos con join() y después muestra el tiempo total.
 * <p>
 * <p>
 * === Ejecución secuencial (FR1) ===
 * Numero de Caracteres: 11 en resource/prueba1.txt        -> 22 ms
 * Numero de Caracteres: 134285 en resource/prueba2.txt    -> 45 ms
 * Numero de Caracteres: 1344320 en resource/prueba3.txt   -> 82 ms
 * Numero de Caracteres: 4032899 en resource/prueba4.txt   -> 184 ms
 * Tiempo total: 333 ms
 * <p>
 * === Ejecución concurrente (FR2) ===
 * Numero de Caracteres: 11 en resource/prueba1.txt
 * Numero de Caracteres: 134285 en resource/prueba2.txt
 * Numero de Caracteres: 1344320 en resource/prueba3.txt
 * Numero de Caracteres: 4032899 en resource/prueba4.txt
 * Tiempo total: 263 ms
 * <p>
 * DIFERENCIAS OBSERVADAS
 * - En la versión secuencial el tiempo total es la suma de lo que tarda cada
 * fichero (22 + 45 + 82 + 184 = 333 ms), porque no empieza uno hasta que
 * termina el anterior.
 * - En la versión concurrente los ficheros se leen a la vez, así que el tiempo
 * total se acerca a lo que tarda el fichero más grande más el coste de crear
 * y gestionar los hilos. Se ha pasado de 333 ms a 263 ms (unos 70 ms menos,
 * un 21% más rápido).
 * - La mejora es limitada porque prueba4.txt es mucho más grande que los demás
 * (tiene cerca del 73% de los caracteres). Él solo tarda unos 184 ms, así que
 * la versión concurrente nunca podría bajar de ese tiempo.
 * - Los 22 ms de prueba1.txt (solo 11 caracteres) no son de leer el fichero,
 * sino del arranque: primera apertura de fichero y carga de clases de Java.
 * - En la versión concurrente el orden de los resultados puede cambiar entre
 * ejecuciones, porque depende de qué hilo termine antes.
 * - Conclusión: los hilos merecen la pena con ficheros grandes y de tamaño
 * parecido en un equipo con varios núcleos. Con ficheros pequeños la mejora
 * es mínima, porque crear hilos también tiene un coste.
 */
public class Lector extends Thread {

    private String nombreFichero;

    public Lector(String nombreFichero) {
        this.nombreFichero = nombreFichero;
    }

    @Override
    public void run() {
        FileReader fr = null;
        int numChar = 0;
        try {
            fr = new FileReader(nombreFichero);
            int caract = fr.read();
            while (caract != -1) {
                numChar++;
                caract = fr.read();
            }
            System.out.println("Numero de Caracteres: " + numChar + " en " + nombreFichero);

        } catch (FileNotFoundException e) {

            System.out.println("Error no encontrado: " + nombreFichero);

        } catch (IOException e) {

            System.out.println("Error de lectura " + nombreFichero + ": " + e.getMessage());
        } finally {

            try {
                if (fr != null) fr.close();
            } catch (IOException e) {
                System.out.println("Error " + nombreFichero);
            }
        }
    }

    /**
     * Valida los argumentos, crea y lanza un hilo por fichero, espera a que
     * terminen todos y muestra el tiempo total de ejecución.
     *
     * @param args rutas de los ficheros de texto
     */
    public static void main(String[] args) {

        long inicio = System.currentTimeMillis();
        ArrayList<Lector> hilos = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            File f = new File(args[i]);
            if (!f.exists()) {

                System.err.println("El fichero no existe: " + args[i]);

            } else if (!f.isFile()) {

                System.err.println("Es una carpeta: " + args[i]);

            } else if (!f.canRead()) {

                System.err.println("No hay permiso de lectura: " + args[i]);

            } else {
                Lector hilo = new Lector(args[i]);
                hilos.add(hilo);
                hilo.start();
            }
        }

        for (Lector hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {

                System.out.println("Se interrumpió la espera del hilo");
            }
        }

        long fin = System.currentTimeMillis();

        System.out.println("Tiempo: " + (fin - inicio) + " ms");
    }
}