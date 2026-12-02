/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {
     public static void main(String[] args) throws InterruptedException {
            Thread ola = new Thread(() ->                    // Runnable (con lambda)
                    System.out.println("Runnable se ejecuta en: " + Thread.currentThread().getName()));
            System.out.println("Antes de start : " + ola.getState()); // NEW
            ola.start();
            // 2) espera 1 segundo
            Thread.sleep(6000);
            System.out.println("Durmiendo      : " + ola.getState());
            // 3) pídele que se detenga
            ola.join(1000); 
            // 4) espera a que termine

            System.out.println("Al terminar    : " + ola.getState()); // TERMINATED
            System.out.println("Fin del programa");
        }
}
