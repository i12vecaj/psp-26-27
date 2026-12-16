import java.net.InetAddress;
import java.net.UnknownHostException;

// Apartado 1 - Información de una URL pasada por la línea de comandos

// El programa recibe una URL (por ejemplo www.google.es) en args[0] y con la
// clase InetAddress saco su nombre, su IP y todas las IP que tiene asociadas.
// Para probarlo: java InfoURL www.google.es

public class InfoURL {

    public static void main(String[] args) {
        // Si no me pasan nada por la línea de comandos aviso y termino
        if (args.length == 0) {
            System.out.println("Uso: java InfoURL <URL o IP>");
            return;
        }

        String url = args[0];

        try {
            // getByName busca la dirección de la URL que le paso
            InetAddress direccion = InetAddress.getByName(url);

            System.out.println("Información de: " + url);
            System.out.println("Nombre del host: " + direccion.getHostName());
            System.out.println("Dirección IP: " + direccion.getHostAddress());
            System.out.println("Nombre canónico: " + direccion.getCanonicalHostName());
            System.out.println("toString(): " + direccion);

            // Una URL puede tener varias IP, las saco todas con getAllByName
            InetAddress[] todas = InetAddress.getAllByName(url);
            System.out.println("Todas sus direcciones:");
            for (InetAddress d : todas) {
                System.out.println("  " + d.getHostAddress());
            }

            // También muestro los datos de mi propio equipo con getLocalHost
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("Mi equipo: " + local.getHostName() + " - " + local.getHostAddress());

        } catch (UnknownHostException e) {
            // Salta si la URL no existe o no hay conexión
            System.out.println("No se ha encontrado la URL: " + url);
        }
    }
}
