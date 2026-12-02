/**
 * P3 (enunciado, parte b): esqueleto del main que se pide completar.
 */
public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {


        Thread sonido = new Thread(new Olas());
        System.out.println(sonido.getState());
        sonido.setPriority(Thread.MAX_PRIORITY);
        sonido.start();
        System.out.println(sonido.getState());
        sonido.join(1000);
        System.out.println(sonido.getState());
        sonido.interrupt();
        System.out.println("Fin del programa");
        while(sonido.isAlive()) {
            System.out.println("Esperando a que termine...");
        }
        System.out.println(sonido.getState());

    }


    static class Olas implements Runnable {

        Olas() {

        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("ola");
                try {
                    Thread.sleep(300);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

