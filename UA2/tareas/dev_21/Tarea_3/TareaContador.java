import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TareaContador implements Runnable {
    private String rutaFichero;
    private long numCaracteres = 0;

    public TareaContador(String rutaFichero) {
        this.rutaFichero = rutaFichero;
    }

    @Override
    public void run() {
        try {
            File fichero = new File(rutaFichero);
            if (!fichero.exists() || !fichero.isFile()) {
                System.err.println("Error: El fichero no existe o no es válido: " + rutaFichero);
                return;
            }
            String contenido = new String(Files.readAllBytes(Paths.get(rutaFichero)));
            numCaracteres = contenido.length();
            System.out.println("Hilo: " + Thread.currentThread().getName() + " | Fichero: " + fichero.getName() + " | Caracteres: " + numCaracteres);
        } catch (IOException e) {
            System.err.println("Error de E/S en " + rutaFichero + ": " + e.getMessage());
        }
    }

    public long getNumCaracteres() {
        return numCaracteres;
    }
}