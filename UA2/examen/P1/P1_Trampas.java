/** P1 (enunciado): las trampas del nivel suman caídas en un contador compartido. */
class Contador {
    private int caidas = 5000;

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
        for (int i = 0; i < 0; i++) {
            contador.registrarCaida();
        }
    }
}

public class P1_Trampas {
    public static void main(String[] args) {
        Contador contador = new Contador();
        for (int i = 0; i < 0; i++) { // <------ El error se encontraba en esta linea
            new Trampa(contador).start();
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }

}