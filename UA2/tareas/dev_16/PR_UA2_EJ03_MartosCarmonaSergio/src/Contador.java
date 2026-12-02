import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Contador {
    public static final long ERROR = -1;

    public static long contar(String nombreFichero) {
        File fichero = new File(nombreFichero);
        if (!fichero.exists()) {
            System.out.println("ERROR: el fichero '" + nombreFichero + "' no existe.");
            return ERROR;
        }
        if (!fichero.isFile()) {
            System.out.println("ERROR: '" + nombreFichero + "' no es un fichero (¿es una carpeta?).");
            return ERROR;
        }
        if (!fichero.canRead()) {
            System.out.println("ERROR: no tengo permiso para leer '" + nombreFichero + "'.");
            return ERROR;
        }

        long contador = 0;

        try (BufferedReader lector = new BufferedReader(
                new FileReader(fichero, StandardCharsets.UTF_8))) {

            int caracter = lector.read();
            while (caracter != -1) {
                contador++;
                caracter = lector.read();
            }

        } catch (IOException e) {
            System.out.println("ERROR al leer '" + nombreFichero + "': " + e.getMessage());
            return ERROR;
        }

        return contador;
    }


    public static void mostrarResultado(String quien, String fichero, long caracteres) {
        if (caracteres == ERROR) {
            System.out.println( quien + fichero + " no se ha podido contar");
        } else {
            System.out.println( quien + fichero + caracteres + " caracteres");
        }
    }
}
