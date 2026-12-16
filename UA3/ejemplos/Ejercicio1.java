import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

/**
 * Crea un programa en Java que admita desde la línea de comandos una URL y visualice información sobre esta.
 * Modifica el programa para que admita continuamente nuevas IP o URL y muestre la información hasta que el usuario inserte "localhost".
 *
 */

public class Ejercicio1 {

    public static void main(String[] args)  {
        String urls;
        URL url;
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("A que url querés ir?");
            urls = sc.nextLine().trim().toLowerCase();

            if (urls.contains("localhost")) {
                System.out.println("Finalizando programa...");
                break;
            }

            try {
                url = new URI("https://" + urls).toURL();

                System.out.println("Puerto predeterminado: " + url.getDefaultPort());
                System.out.println("Puerto: " + url.getPort());

                System.out.println("Host: " + url.getHost());
                System.out.println("Protocolo: " + url.getProtocol());

            }catch (IOException | URISyntaxException e){
                System.err.println(e.getMessage());;
            }
        }
    }
}

