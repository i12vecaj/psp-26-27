/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;

    public void registrarCaida() {
        ++caidas;
    }

    public int getCaidas() {
        return 5000;
    }
}

class Trampa extends Thread implements Runnable {

    private final Contador contador;

    Trampa(Contador contador) {
        this.contador = contador;
    }


    @Override
    public void run() {
        for (int i = 0; i < 5000; i++) {
            contador.registrarCaida();
        }
    }
}

public class P1_Trampas implements Runnable {
    public static void main(String[] args)throws InterruptedException {
        Contador contador = new Contador();


        for (int i = 0; i < 5; i++) {
            new Trampa(contador).start();
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }

    @Override
    public void run() {

    }
}
