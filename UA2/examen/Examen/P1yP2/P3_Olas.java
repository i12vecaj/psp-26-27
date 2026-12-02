/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas implements Runnable{
    public static void main(String[] args) throws InterruptedException {
        P3_Olas olas = new P3_Olas();

        // 1) crea y lanza un hilo con tu tarea Olas
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        Thread hilo1 = new Thread(olas,"Olas");
        hilo1.start();
        Thread.sleep(300);



        System.out.println("Fin del programa");
    }

    @Override
    public void run() {
            for (int i = 0; i < 1000; i++) {
            }
            System.out.println(Thread.currentThread().getName()+" |Ha terminado ");
    }
}


