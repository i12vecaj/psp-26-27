package PartePracticaEx;

public class P3_Olas {
    public static void main(String[] args) {
        Thread hiloOlas = new Thread(new Olas());
        hiloOlas.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            hiloOlas.interrupt();
            Thread.currentThread().interrupt();
            return;
        }

        hiloOlas.interrupt();
        try {
            hiloOlas.join();
        } catch (InterruptedException e) {
            hiloOlas.interrupt();
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Fin del programa");
    }

    private static class Olas implements Runnable {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("ola");
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}
