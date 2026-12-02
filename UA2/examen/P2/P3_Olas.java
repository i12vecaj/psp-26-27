public class P3_Olas implements Runnable {
    int olas = 0;
    @Override
    public void run() {
        olas++;
        System.out.println("Olas pasadas: " + olas);
        try{
            Thread.sleep(300);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    static void main() throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        Thread ola = new Thread(new P3_Olas(), "Ola 1");
        System.out.println(ola.getState());
        ola.start();
        ola.join();
        // 2) espera 1 segundo
        ola.sleep(1000);
        System.out.println(ola.getState());
        // 3) pídele que se detenga
        ola.interrupt();
        // 4) espera a que termine
        System.out.println("Fin del programa");
        System.out.println(ola.getState());

    }
}
