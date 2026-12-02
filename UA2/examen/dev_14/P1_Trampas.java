// P1 Trampas - Federico Lora

package UA2.examen.dev_14;

// el contador de caidas que comparten las trampas
class Contador {
    private int caidas = 0;

    // solo entra un hilo a la vez
    public synchronized void registrarCaida() {
        caidas++;
    }

    public synchronized int getCaidas() {
        return caidas;
    }
}

// trampa del nivel que suma 1000 caidas
class Trampa implements Runnable {
    private final Contador contador;

    Trampa(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contador.registrarCaida();

        }
        System.out.println(Thread.currentThread().getName() + " termina");
    }
}

public class P1_Trampas {
    public static void main(String[] args) {
        Contador contador = new Contador();
        String[] nombres = {"Pinchos", "Agua", "Bola de pinchos", "Macetas", "Puente"};
        Thread[] trampas = new Thread[nombres.length];

        // creo y lanzo las trampas con el mismo contador
        for (int i = 0; i < trampas.length; i++) {
            trampas[i] = new Thread(new Trampa(contador), nombres[i]);
            trampas[i].start();
        }

        // espero a que acaben
        for (int i = 0; i < trampas.length; i++) {
            try {
                trampas[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Se interrumpio la espera de " + trampas[i].getName());
                System.exit(1);
            }
        }

        // muestro el total
        System.out.println("Caidas totales de Coco " + contador.getCaidas());
    }
}

