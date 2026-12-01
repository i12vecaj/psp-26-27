package clasedos.actividadclasedos.actividad2;

/** Aqui instanciamos las variables para poder crear un hilo y en el run extendemos de trhead para poder usar
 * el metodo añadirSaldo
 */

public class ClaseExtendienteDeThread extends Thread {

    //ATRIBUTOS
    private CuentaCorriente cuenta;
    private double cantidad;
    private String persona;

    //METODOS
    public ClaseExtendienteDeThread(CuentaCorriente cuenta, double cantidad, String persona) {
        this.cuenta = cuenta;
        this.cantidad = cantidad;
        this.persona = persona;
    }

    @Override
    public void run() {
        cuenta.añadirSaldo(cantidad,persona);
    }
}
