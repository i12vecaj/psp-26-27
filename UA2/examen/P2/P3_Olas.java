

public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {
        Thread hiloOlas = new Thread(new Olas());
        hilosOlas.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();w
        }

        hiloOlas.interrupt();


        System.out.println("Fin del programa");
    }
}