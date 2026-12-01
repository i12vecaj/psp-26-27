public class ClaseExtiendeThread extends Thread{
    //ATRIBUTOS
    private CuentaCorriente cuenta;
    private double cantidad;
    private String persona;
    //CONSTRUCTOR
    public ClaseExtiendeThread(CuentaCorriente cuenta, double cantidad, String persona) {
        this.cuenta = cuenta;
        this.cantidad = cantidad;
        this.persona = persona;
    }

    @Override
    public void run() {
        cuenta.añadirSaldo(cantidad,persona);
    }
}
