package UA3.Tareas;

/*
Crea un programa en Java que admita desde la línea de comandos una
URL y visualice información sobre esta. Modifica el programa para
que admita continuamente nuevas IP o URL y muestre la información
hasta que el usuario inserte "localhost".
*/
import java.net.InetAddress;
import java.util.Scanner;
import java.net.*;

public class Tarea1_UA3_jaime {
    static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String entrada = "";

        System.out.println("--- Visualizador de informacion ---");

        while(true){
            System.out.println("Introduce la Url");
            entrada = scn.nextLine();

            if(entrada.equalsIgnoreCase("localhost")){
                System.out.println("Programa cerrado.");
                break;
            }

            try {
                InetAddress direccion = InetAddress.getByName(entrada);
                System.out.println("--- Si es una InetAddress  ---");
                System.out.println("Informacion obtenida de " + entrada + ":");
                System.out.println("  Nombre del Host: " + direccion.getHostName());
                System.out.println("  Dirección IP:    " + direccion.getHostAddress());
                System.out.println("  Nombre Canónico: " + direccion.getCanonicalHostName());



                if (!entrada.startsWith("http://") &&
                        !entrada.startsWith("https://")) {

                    entrada = "http://" + entrada;
                }

                URL url = new URL(entrada);

                System.out.println("--- Si es una Url  ---");
                System.out.println("\nURL completa: " + url);
                System.out.println("Protocolo: " + url.getProtocol());
                System.out.println("Host: " + url.getHost());
                System.out.println("Puerto: " + url.getPort());
                System.out.println("Archivo: " + url.getFile());
                System.out.println("Ruta: " + url.getPath());
                System.out.println("Consulta: " + url.getQuery());
                System.out.println("Autoridad: " + url.getAuthority());
                System.out.println("Puerto predeterminado: " + url.getDefaultPort());

                System.out.println("====================================");
            } catch (UnknownHostException e) {
                System.err.println("Error: No se pudo encontrar el host '" + entrada + "'");
            }catch (MalformedURLException e) {
                System.err.println("Error: URL incorrecta.");
            }
        }
    }
}