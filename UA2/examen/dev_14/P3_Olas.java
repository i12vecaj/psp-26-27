// P3 Olas - Federico Lora

package UA2.examen.dev_14;

// tarea que imprime ola cada 300 ms
class Olas implements Runnable {

    @Override
    public void run() {
        // sigo mientras no me interrumpan
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("ola");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                // vuelvo a marcar para salir del bucle
                Thread.currentThread().interrupt();
                System.out.println("Las olas se paran correctmente");
            }
        }
    }
}

public class P3_Olas {
    public static void main(String[] args) {
        // creo el hilo de las olas
        Thread olas = new Thread(new Olas(), "Olas");
        System.out.println("Estado antes de start " + olas.getState());

        // lo lanzo y espero 1 segundo
        olas.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main interrrumpido ");
        }
        System.out.println("------------");
        System.out.println("Estado mientras duerme " + olas.getState());
        System.out.println("------------");

        // lo paro pare
        olas.interrupt();

        // espero a que termine
        try {
            olas.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpio la espera de " + olas.getName());
            System.exit(1);
        }
        System.out.println("Para acabar el program");
        System.out.println("---------");
        System.out.println("Estado al terminar " + olas.getState());
        System.out.println("Fin del programa");
    }
}
