// UA3 Tarea 1 - Federico Lora
package UA3.tareas.dev_14.tarea_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;

public class ua3tarea1 {

    // palabra para terminar el programa
    static final String SALIR = "localhost";

    public static void main(String[] args) {
        System.out.println("Buscador de red de Fede");

        // solo dejo pasar una url por argumentos
        if (args.length > 1) {
            System.err.println("Solo se admite una URL o una IP");
            System.err.println("Uso java UA3.tareas.dev_14.tarea_1.ua3tarea1 [URL o IP]");
            System.exit(1);
        }

        // miro primero la que viene por argumentos
        boolean seguir = true;
        if (args.length == 1) {
            seguir = atender(args[0]);
        }

        // pido mas hasta que escriba localhost
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        try {
            while (seguir) {
                System.out.println();
                System.out.println("Escribe una URL o una IP, " + SALIR + " para salir");
                String entrada = teclado.readLine();
                if (entrada == null) {
                    seguir = false;
                } else {
                    seguir = atender(entrada);
                }
            }
        } catch (IOException e) {
            System.err.println("No se puede leer del teclado");
            System.exit(2);
        }
        System.out.println("Fin del programa");
    }

    // mira lo escrito y dice si hay que seguir
    private static boolean atender(String entrada) {
        String texto = entrada.trim();
        if (texto.equalsIgnoreCase(SALIR)) {
            return false;
        }
        if (texto.isEmpty()) {
            System.err.println("No has escrito nada");
        } else if (texto.contains("://")) {
            mostrarUrl(texto);
        } else if (texto.contains("/")) {
            System.err.println("Escribe la URL entera, con http:// o https://");
        } else {
            mostrarMaquina(texto);
        }
        return true;
    }

    // muestra las partes de la url
    private static void mostrarUrl(String texto) {
        try {
            URL url = new URL(texto);
            System.out.println("Datos de la URL");
            System.out.println("  URL completa       " + url.toString());
            System.out.println("  Protocolo          " + url.getProtocol());
            System.out.println("  Maquina            " + url.getHost());
            // si no lleva puerto muestro el normal
            if (url.getPort() == -1) {
                System.out.println("  Puerto             " + url.getDefaultPort() + " (por defecto)");
            } else {
                System.out.println("  Puerto             " + url.getPort());
            }
            // solo muestro ruta y consulta si las hay
            if (!url.getPath().isEmpty()) {
                System.out.println("  Ruta               " + url.getPath());
            }
            if (url.getQuery() != null) {
                System.out.println("  Consulta           " + url.getQuery());
            }

            // busco tambien la ip de la maquina
            if (url.getHost().isEmpty()) {
                System.err.println("La URL no tiene nombre de maquina");
            } else {
                mostrarMaquina(url.getHost());
            }
        } catch (MalformedURLException e) {
            System.err.println("La URL no es valida " + texto);
        }
    }

    // muestra el nombre y las ip de una maquina
    private static void mostrarMaquina(String nombre) {
        try {
            InetAddress[] direcciones = InetAddress.getAllByName(nombre);
            System.out.println("Datos de la maquina");
            System.out.println("  Nombre             " + direcciones[0].getHostName());
            System.out.println("  Nombre completo    " + direcciones[0].getCanonicalHostName());
            // puede tener varias ip
            for (int i = 0; i < direcciones.length; i++) {
                System.out.println("  Direccion IP       " + direcciones[i].getHostAddress());
            }
        } catch (UnknownHostException e) {
            System.err.println("No encuentro la maquina " + nombre);
        }
    }
}
