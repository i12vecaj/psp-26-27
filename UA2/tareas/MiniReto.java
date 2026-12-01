public class MiniReto {
    public static void main(String[] args) throws InterruptedException {
        Runnable tarea = new Runnable() {
            public void run() {
                for (int i = 0; i < 5; i++) {
                    System.out.println(Thread.currentThread().getName());
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        };

        Thread h1 = new Thread(tarea, "hilo-1");
        Thread h2 = new Thread(tarea, "hilo-2");
        Thread h3 = new Thread(tarea, "hilo-3");

        h1.start();
        h2.start();
        h3.start();

        h1.join();
        h2.join();
        h3.join();
    }
}