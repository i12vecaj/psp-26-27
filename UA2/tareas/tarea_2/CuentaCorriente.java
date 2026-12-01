package clasedos.actividadclasedos.actividad2;

/** En esta clase estan los metodos que tiene la cuenta corriente, un constructor, getter and setters, y
 *  un pequeño metodo dormir para mandar a dormir a los hilos, ademas de un metodo añadir saldo que añade el saldo
 *  y te dice lo que habia y lo que hay.
 *
 */

public class CuentaCorriente {

    // ATRIBUTOS
    private double saldoDeCuenta;

    //METODOS
    public CuentaCorriente(double saldoDeCuenta) {
        this.saldoDeCuenta = saldoDeCuenta;
    }

    public double getSaldoDeCuenta() {
        dormirHilo();
        return saldoDeCuenta;
    }

    public void setSaldoDeCuenta(double saldoDeCuenta) {
        dormirHilo();
        this.saldoDeCuenta = saldoDeCuenta;
    }

    public void dormirHilo() {
        int tiempo = (int)(Math.random() * 1751) + 250;
        try {
            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void añadirSaldo(double num,String persona) {
        System.out.println("Saldo de cuenta antes: "+saldoDeCuenta);
        setSaldoDeCuenta(getSaldoDeCuenta() + num);
        System.out.println("Saldo de cuenta despues: "+saldoDeCuenta);
        System.out.println("Ingreso realizado por: "+persona);
    }
}
