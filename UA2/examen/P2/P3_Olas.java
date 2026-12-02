/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        System.out.println("Fin del programa");
    }

    class ola implements Runnable   {
        Contador baja = new Contador();
        Contador alta = new Contador();

        @Override
        public void run() {

        }
        alta.setPriority(Thread.MAX_PRIORITY);  // 10

        baja.start();
        alta.start();
        Thread.sleep(1000);
        Thread.interrupted();
        baja.join();
        alta.join();

        System.out.println("Fin de programa : ");

    }

}
