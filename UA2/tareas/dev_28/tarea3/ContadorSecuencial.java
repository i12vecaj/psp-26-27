import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

// FR1 - Ejecución secuencial

// El programa recibe por los argumentos los ficheros de texto y cuenta
// cuantos caracteres tiene cada uno. Se leen de uno en uno, hasta que no
// acaba el primero no empieza el segundo.
// Al final saca lo que ha tardado en total con currentTimeMillis().
// Los argumentos los paso desde la configuración de IntelliJ.
public class ContadorSecuencial {

    public static void main(String[] args) {
        long t_total = ejecutar(args);
        if (t_total >= 0) {
            System.out.println("Tiempo total (secuencial): " + t_total + " ms");
        }
    }

    // Cuenta los ficheros uno detrás de otro y devuelve el tiempo
    // lo hago en un método aparte para usarlo también en el FR3
    public static long ejecutar(String[] ficheros) {
        if (ficheros.length == 0) {
            System.err.println("Error: no se ha indicado ningún fichero en los argumentos");
            return -1;
        }

        long t_comienzo, t_fin;
        t_comienzo = System.currentTimeMillis();

        for (String fichero : ficheros) {
            long caracteres = contarCaracteres(fichero);
            if (caracteres >= 0) {
                System.out.println(fichero + ": " + caracteres + " caracteres");
            }
        }

        t_fin = System.currentTimeMillis();
        return t_fin - t_comienzo;
    }

    // Lee el fichero caracter a caracter y va sumando 1 al contador
    // Control de errores: si no existe, es una carpeta o falla al leer
    // saca el error y devuelve -1, y sigue con los demás ficheros
    // Este método lo usan también los hilos del FR2
    public static long contarCaracteres(String fichero) {
        File f = new File(fichero);
        if (!f.exists()) {
            System.err.println("Error: el fichero " + fichero + " no existe");
            return -1;
        }
        if (!f.isFile()) {
            System.err.println("Error: " + fichero + " no es un fichero");
            return -1;
        }

        long contador = 0;
        try (BufferedReader lector = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            while (lector.read() != -1) {
                contador++;
            }
        } catch (IOException e) {
            System.err.println("Error al leer el fichero " + fichero + ": " + e.getMessage());
            return -1;
        }
        return contador;
    }
}
