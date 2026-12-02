import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class ContadorCaracteres {
    // Al realizar los cambios vamos a introducir un candado para sinronizar los elementos sensibles
    // en este caso pendientes y total que son los elementos que van a cambiar en funcion de la resoluion de los hilos.
    private static final Object candado = new Object();
    private static int pendientes;
    private static long total;
// Creamos el metodo contar que es el que vamos a utilizar en todos los hilos para el ejercicio.
    static long contar(String ruta) throws IOException {

        long total = 0;
        try (FileReader fr = new FileReader(ruta, StandardCharsets.UTF_8)) {
            while (fr.read() != -1) {
                total++;
            }
        }
        return total;
    }
//Debemos añadir el InterruptedExcepction a la hora de introducir la programación concurrente, el wait necesitará tener el control de errores.
    public static void main(String[] args) throws InterruptedException {
        if (args.length == 0) {
            System.err.println("Comando vacío");
            System.exit(1);
        }
        long inicio = System.nanoTime();
        //Asignamos como "documentos pendientes" la totalidad de la longitud del argumento, este "pendiente" irá descendiendo en función de que se vayan resolviendo los hilos.
        pendientes = args.length;
        // Un hilo por fichero
        for (String ruta : args) {
            new Thread(() -> {
                long num = 0;
                try {
                    num = contar(ruta);

                    System.out.println(num + "caracteres en: )" + ruta);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                //En este punto usamos el candado para trabajar sobre los objetos sensibles, cuando acabamos utilizamos notify.All para desbloquear ese candado.
                // Cuando descendemos "pendientes" lo que hacemos es ir avanzando en el array, notificar de que hay un elemento menos a contar.
                } finally {
                    synchronized (candado) {
                        total += num;
                        pendientes--;
                        candado.notifyAll();
                    }
                }
            }, "contador-" + ruta).start();
            // main espera hasta que no quede ningún hilo pendiente
            long resultado;
            synchronized (candado) {
                while (pendientes > 0) {
                    candado.wait();
                }
                resultado = total;
            }
            long ms = (System.nanoTime() - inicio) / 1000000;
            System.out.println("Total de carateres: )" + resultado + "en: " + ms);
        }
    }
}