package UA2.Examen;

/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;

    public void registrarCaida() {
        caidas++;
    }

    public int getCaidas() {
        return caidas;
    }
}

class Trampa extends Thread {
    private final Contador contador;

    Trampa(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contador.registrarCaida();
        }
    }
}

public class P1_Trampas {
    public static void main(String[] args) throws InterruptedException {

        Contador contador = new Contador();
        Trampa[] trampas = new Trampa[5];

        for (int i = 0; i < 5; i++) {
            trampas[i] = new Trampa(contador);
            trampas[i].start();
        }

        for (int i = 0; i < 5; i++) {
            trampas[i].join();
        }

        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
