
public class HiloContador extends Thread {

    private String nombreFichero;

    public HiloContador(String nombreFichero) {
        this.nombreFichero = nombreFichero;
    }

    // Lo que hace el hilo cuando se llama a start()
    @Override
    public void run() {
        int caracteres = ContadorCaracteres.contarCaracteres(nombreFichero);
        if (caracteres != -1) {
            System.out.println(getName() + " -> " + nombreFichero + ": " + caracteres + " caracteres");
        }
    }
}