import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;

// Tarea 1 UA3 (primera parte): recibe una URL por la linea de comandos y muestra su informacion.
// Si lo que se pasa no tiene protocolo (por ejemplo www.google.es o 8.8.8.8) se toma como nombre de maquina o IP.

public class ua3tarea1fr1 {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Uso: java ua3tarea1fr1 <URL o IP>");
            System.out.println("Ejemplo: java ua3tarea1fr1 https://www.google.es/search?q=java");
            System.exit(1);
        }
        mostrarInformacion(args[0]);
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
