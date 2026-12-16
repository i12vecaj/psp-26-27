import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String entrada = args.length > 0 ? args[0] : "";

        while (!entrada.equalsIgnoreCase("localhost")) {
            if (!entrada.isEmpty()) {
                try {
                    String host = entrada;

                    if (entrada.contains("://")) {
                        URL url = URI.create(entrada).toURL();
                        host = url.getHost();
                        System.out.println("Protocolo: " + url.getProtocol());
                        System.out.println("Host: " + host);
                        System.out.println("Puerto: " + url.getPort());
                        System.out.println("Puerto por defecto: " + url.getDefaultPort());
                        System.out.println("Ruta: " + url.getPath());
                        System.out.println("Consulta: " + url.getQuery());
                    }

                    InetAddress ip = InetAddress.getByName(host);
                    System.out.println("Nombre: " + ip.getHostName());
                    System.out.println("IP: " + ip.getHostAddress());
                    System.out.println("Nombre canónico: " + ip.getCanonicalHostName());
                } catch (Exception e) {
                    System.out.println("No se pudo obtener información de: " + entrada);
                }
            }

            System.out.print("\nIntroduce una IP o URL (localhost para salir): ");
            entrada = sc.nextLine().trim();
        }
    }
}
