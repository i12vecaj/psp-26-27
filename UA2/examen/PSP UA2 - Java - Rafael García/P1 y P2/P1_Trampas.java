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
        for (int i = 0; i < 5000; i++) {
            contador.registrarCaida();
        }
    }
}

public class P1_Trampas {
    public static void main(String[] args) {
        Contador contador = new Contador();
        for (int i = 0; i < 5; i++) {
            new Trampa(contador).start();
        }
        System.out.println("Caídas totales: " + contador.getCaidas());
    }
}

// a) (0,5 puntos) Hay un fallo en main por el que a menudo se imprime un valor muy inferior a 5000,
// incluso aunque no hubiera ninguna condición de carrera. Indica cuál es y corrígelo.
// Es dentro del public void run que el valor de i < 1000 tendría que ser 5000 no 1000.
//b) (0,5 puntos) Una vez corregido ese fallo, ¿se garantiza que siempre se imprima 5000? Justifica tu respuesta.
// Si, porque es el máximo que le he puesto para que no supere los 5000
//c) (0,5 puntos) Corrige la clase Contador para que el resultado sea siempre correcto.
//
//d) (0,5 puntos) Reescribe Trampa implementando Runnable y adapta el main (lanzamiento,
// espera y gestión de InterruptedException).
//