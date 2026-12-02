/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas extends Thread {
    public static void main(String[] args) throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        Thread hilo = new Thread(new Olas());
        hilo.start();

        Thread.sleep(1000);

        hilo.interrupt();
        hilo.join();

        System.out.println("Fin del programa");
    }
}
