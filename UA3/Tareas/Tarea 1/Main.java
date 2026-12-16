package tema3.ejemplos;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
public class Main {
    static void main() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una URL");
        String direccion = sc.nextLine();
        while (!direccion.toLowerCase().equals("localhost")){
            while (direccion.isEmpty()){
                System.out.println("La URL no puede estar vacia");
                System.out.println("Introduzca una URL valida");
                direccion = sc.nextLine();
            }
            if (!direccion.startsWith("https://")){
                direccion = "https://" + direccion;
            }
            URL url = new URL(direccion);
            URLConnection cnx = url.openConnection();
            //Vemos la URL
            System.out.println("Direccion " + cnx.getURL());
            //Vemos la ultima fecha en la que se modifico
            Date fecha = new Date(cnx.getLastModified());
            System.out.println("Fecha de modificacion: " +  fecha);
            //Tipo de contenido
            System.out.println("Tipo de contenido: " + cnx.getContentType());
            //Longitud del contenido
            System.out.println("Longitud del contenido: "+cnx.getContentLengthLong());
            System.out.println("Introduzca la siguiente URL");
            direccion = sc.nextLine();
        }
    }
}