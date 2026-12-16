package UA3.Tareas.dev_08.tarea_1;

import java.net.InetAddress;
import java.net.URL;
import java.util.Scanner;

public class ua3tarea1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String entrada = args.length > 0 ? args[0] : sc.nextLine();

		while (!entrada.equalsIgnoreCase("localhost")) {
			try {
				String host = entrada.contains("://") ? new URL(entrada).getHost() : entrada;
				InetAddress dir = InetAddress.getByName(host);
				System.out.println("Host: " + dir.getHostName());
				System.out.println("IP: " + dir.getHostAddress());
				System.out.println("Nombre canonico: " + dir.getCanonicalHostName());
			} catch (Exception e) {
				System.out.println("No se ha encontrado " + entrada);
			}

			System.out.print("\nIntroduce una URL o IP (localhost para salir): ");
			entrada = sc.nextLine();
		}
	}
}
