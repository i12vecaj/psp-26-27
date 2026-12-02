public class Hilo extends Thread {

    private String fichero;
    private long resultado = Contador.ERROR;

    public Hilo(String nombreHilo, String fichero) {
        super(nombreHilo);             // le ponemos nombre al hilo
        this.fichero = fichero;
    }

    @Override
    public void run() {
        resultado = Contador.contar(fichero);
    }

    public String getFichero() {
        return fichero;
    }

    public long getResultado() {
        return resultado;
    }
}