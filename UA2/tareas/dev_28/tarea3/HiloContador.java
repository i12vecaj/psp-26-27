// FR2 - Hilo que cuenta los caracteres de un fichero

// Cada hilo tiene su fichero y cuenta solo ese, no comparten nada entre
// ellos. Para contar llamo al mismo método del FR1 así no repito código.
public class HiloContador extends Thread {

    private final String fichero;

    public HiloContador(String fichero) {
        super("Hilo-" + fichero);
        this.fichero = fichero;
    }

    @Override
    public void run() {
        long caracteres = ContadorSecuencial.contarCaracteres(fichero);
        if (caracteres >= 0) {
            System.out.println(getName() + " ha terminado -> " + fichero + ": "
                    + caracteres + " caracteres");
        }
    }
}
