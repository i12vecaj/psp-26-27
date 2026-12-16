import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Tarea1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce una URL");

        String entrada=sc.nextLine();

        while (!entrada.equals("localhost")){
            try {
                if (!entrada.contains("://")){
                    entrada="http://"+entrada;
                }
                URL url = new URL (entrada);
                InetAddress direccion = InetAddress.getByName(url.getHost());
                System.out.println("BNonmbre "+direccion.getHostName());
                System.out.println("IP"+direccion.getHostAddress());
                System.out.println("Nombre canonico "+direccion.getCanonicalHostName());
                System.out.println("Protocolo"+url.getProtocol());
                System.out.println("Ruta "+url.getPath());
            }catch (Exception e){
                System.out.println("Error en la dirección");
            }
            System.out.println("Introduce otra URL");
            entrada = sc.nextLine();
        }
        System.out.println("Fin ");
        sc.close();


    }
}