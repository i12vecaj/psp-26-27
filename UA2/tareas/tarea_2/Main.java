package clasedos.actividadclasedos.actividad2;

/** Creo una cuenta comun para todo y genero los hilos ademas de usarlo,
 * FR4: La diferencia es que con syncronized usan la misma cuenta y uno necesita esperar al anterior para poder ingresar
 * sin esto ingresan todos a la vez y es aleatorio.
 */

public class Main {
    static void main() throws InterruptedException {
        CuentaCorriente cuenta = new CuentaCorriente(1000);
        System.out.println("Saldo inicial: "+cuenta.getSaldoDeCuenta());
        System.out.println("--------------------------------");

        ClaseExtendienteDeThread h1 = new ClaseExtendienteDeThread(cuenta,100,"Pablo");
        ClaseExtendienteDeThread h2 = new ClaseExtendienteDeThread(cuenta,200,"Ian");
        ClaseExtendienteDeThread h3 = new ClaseExtendienteDeThread(cuenta,200,"Maria");
        h1.start();
        h2.start();
        h3.start();
        h1.join();
        h2.join();
        h3.join();
        System.out.println();
        System.out.println("Saldo al finalizar: "+cuenta.getSaldoDeCuenta());
    }
}
