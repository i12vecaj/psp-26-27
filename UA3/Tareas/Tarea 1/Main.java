import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class Main {
    static void main() {
        try{
            Scanner sc=new Scanner(System.in);
            System.out.println("Inserte URL: ");
            String llave=sc.nextLine();
            while (!llave.equalsIgnoreCase("localhost")){
                if(!llave.equalsIgnoreCase("localhost")){
                    try{
                        InetAddress dir= InetAddress.getByName(llave);
                        System.out.println(dir.getHostName());
                        System.out.println(dir.getHostAddress());
                        System.out.println(dir.hashCode());
                        System.out.println("Inserta localhost para salir:");
                        String llave2=sc.nextLine();
                        if(llave2.equalsIgnoreCase("localhost")){
                            return;
                        }
                    }catch (Exception e){
                        System.out.println("No se encuentra: "+llave);
                        return;
                    }
                }else{
                    return;
                }
            }

        }catch (Exception e){
            System.out.println("Error interrumpido");
        }

    }
}
