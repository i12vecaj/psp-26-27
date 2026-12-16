import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Tarea1 {
    static void main(String[] args) {
        try {
            int contador=0;
            Scanner sc = new Scanner(System.in);
            String linea="";
            System.out.println("Introduce URL MOTHER FUCKER");
            while (!linea.equalsIgnoreCase("localhost")){
                if (contador>0){
                    System.out.println("vuelve a poner Url");
                }

                linea= sc.nextLine();
                mostrarinfo(linea);
                System.out.println("introduce localhost para cerrar");
                String llave = sc.nextLine();
                contador++;
                if (llave.equalsIgnoreCase("localhost")){
                    return;
                }
            }
        } catch (Exception e) {
            System.out.println("fallo");
        }
    }
    public static void mostrarinfo(String linea){
        try {

            InetAddress dir = InetAddress.getByName(linea);
            System.out.println("Nombre del Host: "+dir.getHostName());
            System.out.println("Direccion: "+dir.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Informacion Url no extraida");
        }
    }
}
