import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;

// Tarea 1 UA3 (segunda parte): igual que la primera pero va pidiendo URL o IP una detras de otra
// hasta que el usuario escribe "localhost". La primera se puede pasar tambien por la linea de comandos.

public class ua3tarea1fr2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String texto;

        if (args.length > 0) {
            texto = args[0];
        } else {
            System.out.print("Escribe una URL o IP (localhost para terminar): ");
            texto = teclado.nextLine().trim();
        }

        while (!texto.equalsIgnoreCase("localhost")) {
            if (!texto.isEmpty()) {
                mostrarInformacion(texto);
            }
            System.out.print("Escribe una URL o IP (localhost para terminar): ");
            if (!teclado.hasNextLine()) {
                break;      // se ha cerrado la entrada
            }
            texto = teclado.nextLine().trim();
        }

        System.out.println("Fin del programa");
        teclado.close();
    }

    // muestra los datos de la URL (si lo es) y de la maquina a la que apunta
    static void mostrarInformacion(String texto) {
        String maquina = texto;

        System.out.println("==================================================");
        try {
            URL url = new URL(texto);
            System.out.println("Datos de la URL " + url);
            System.out.println("\tProtocolo: " + url.getProtocol());
            System.out.println("\tMaquina: " + url.getHost());
            System.out.println("\tPuerto: " + url.getPort() + " (por defecto " + url.getDefaultPort() + ")");
            System.out.println("\tRuta: " + url.getPath());
            System.out.println("\tConsulta: " + url.getQuery());
            System.out.println("\tFichero: " + url.getFile());
            maquina = url.getHost();
        } catch (MalformedURLException e) {
            System.out.println("\"" + texto + "\" no tiene protocolo, se toma como maquina o IP");
        }

        if (maquina.isEmpty()) {
            System.out.println("La URL no tiene maquina, no se puede sacar su IP");
            return;
        }

        try {
            InetAddress direccion = InetAddress.getByName(maquina);
            System.out.println("Datos de la maquina " + maquina);
            System.out.println("\tNombre: " + direccion.getHostName());
            System.out.println("\tIP: " + direccion.getHostAddress());
            System.out.println("\tNombre canonico: " + direccion.getCanonicalHostName());
            System.out.println("\tTodas sus IP:");
            InetAddress[] todas = InetAddress.getAllByName(maquina);
            for (int i = 0; i < todas.length; i++) {
                System.out.println("\t\t" + todas[i].getHostAddress());
            }
        } catch (UnknownHostException e) {
            System.out.println("No se ha encontrado la maquina " + maquina);
        }
        System.out.println("==================================================");
    }
}
