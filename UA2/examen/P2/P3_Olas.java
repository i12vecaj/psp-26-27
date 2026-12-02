import java.util.concurrent.ThreadLocalRandom;

/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {
    static String contador = "ola";

    static void main(String[] args) throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        Thread th1 = new contadorThreads();
        th1.start();
        // 2) espera 1 segundo
        Thread.sleep(300);
        // 3) pídele que se detenga
        th1.wait();
        // 4) espera a que termine

        System.out.println("Fin del programa");
    }

    static class contadorThreads extends Thread {
        public void run() {
            contador = contador;
            System.out.println("hilo: " + getId());
            System.out.println("contador: " + contador);
        }
    }
}