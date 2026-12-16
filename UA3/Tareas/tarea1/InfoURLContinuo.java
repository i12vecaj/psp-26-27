import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

// Apartado 2 - Pedir URL o IP continuamente hasta escribir "localhost"

// Es el mismo programa que InfoURL pero ahora en vez de leer args[0] lo meto
// en un bucle con Scanner. Cada vez que escribo una URL o una IP me muestra
// su información y cuando escribo "localhost" lo muestro una última vez y
// el programa termina.

public class InfoURLContinuo {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String texto;

        do {
            System.out.print("Escribe una URL o una IP (localhost para salir): ");
            texto = teclado.nextLine().trim();
            mostrarInformacion(texto);
        } while (!texto.equalsIgnoreCase("localhost"));

        System.out.println("Has escrito localhost, fin del programa.");
        teclado.close();
    }

    // Saco la información con InetAddress igual que en el apartado 1
    private static void mostrarInformacion(String texto) {
        try {
            InetAddress direccion = InetAddress.getByName(texto);

            System.out.println("Nombre del host: " + direccion.getHostName());
            System.out.println("Dirección IP: " + direccion.getHostAddress());
            System.out.println("Nombre canónico: " + direccion.getCanonicalHostName());

            InetAddress[] todas = InetAddress.getAllByName(texto);
            System.out.println("Todas sus direcciones:");
            for (InetAddress d : todas) {
                System.out.println("  " + d.getHostAddress());
            }
        } catch (UnknownHostException e) {
            // Si me equivoco al escribir la URL el programa sigue pidiendo otra
            System.out.println("No se ha encontrado: " + texto);
        }
        System.out.println();
    }
}
