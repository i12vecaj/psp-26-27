package PruebaClasesExamen;

public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {
        Thread hilo = new Thread(new Olas());
        hilo.start();

        Thread.sleep(1000);

        hilo.interrupt();
        hilo.join();

        System.out.println("Fin del programa");
    }
}

