/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 0;

    public int registrarCaida() {
        caidas++;
        return caidas;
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
    public static void main(String[] args) {
        Contador contador = new Contador();
        for (int i = 0; i < 5; i++) {
            new Trampa(contador).run();
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}
