import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;

public class InfoRed {

    public static void main(String[] args) {
        // 1. Si se pasa una URL por línea de comandos, la consultamos al inicio
        if (args.length > 0 && !args[0].isBlank()) {
            mostrarInfo(args[0].trim());
        } else {
            System.out.println("No se pasó URL inicial por argumentos (puedes introducirla ahora).");
        }

        // 2. Bucle continuo hasta que el usuario introduzca "localhost"
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            while (true) {
                System.out.print("\nIntroduce una IP o URL (o 'localhost' para salir): ");
                String entrada = br.readLine();

                if (entrada == null) {
                    break;
                }

                entrada = entrada.trim();
                if (entrada.isEmpty()) {
                    System.out.println("Aviso: entrada vacía, introduce una IP o URL válida.");
                    continue;
                }

                // Condición de parada solicitada
                if (entrada.equalsIgnoreCase("localhost")) {
                    System.out.println("Saliendo del programa...");
                    break;
                }

                mostrarInfo(entrada);
            }
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        }
    }

    private static void mostrarInfo(String entrada) {
        try {
            String host = extraerHost(entrada);
            InetAddress direccion = InetAddress.getByName(host);

            System.out.println("--- Información de red ---");
            System.out.println("Entrada       : " + entrada);
            System.out.println("Host / Nombre : " + direccion.getHostName());
            System.out.println("Dirección IP  : " + direccion.getHostAddress());
            System.out.println("Canonical   : " + direccion.getCanonicalHostName());

            // Si venía con protocolo (http/https), mostramos también detalles de la URL
            if (entrada.contains("://")) {
                URL url = URI.create(entrada).toURL();
                int puerto = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
                System.out.println("Protocolo     : " + url.getProtocol());
                System.out.println("Puerto        : " + puerto);
                System.out.println("Ruta (path)   : " + (url.getPath().isEmpty() ? "/" : url.getPath()));
            }
        } catch (UnknownHostException e) {
            System.err.println("Error: no se ha podido resolver el host o IP '" + entrada + "'.");
        } catch (IllegalArgumentException | IOException e) {
            System.err.println("Error al procesar la URL/IP '" + entrada + "': " + e.getMessage());
        }
    }

    private static String extraerHost(String entrada) {
        if (entrada.contains("://")) {
            URI uri = URI.create(entrada);
            if (uri.getHost() != null) {
                return uri.getHost();
            }
        }
        // Si escriben algo como "example.com/ruta", nos quedamos con la parte del host
        int barra = entrada.indexOf('/');
        return barra != -1 ? entrada.substring(0, barra) : entrada;
    }
}