public class ua2tarea2 {

    public static void main(String[] args) {
        CuentaCorriente cuenta = new CuentaCorriente(1000);

        try {
            System.out.println("Saldo inicial: " + cuenta.getSaldo());
        } catch (InterruptedException e) {
            System.out.println("Se interrumpió la lectura.");
            return;
        }

        Ingreso[] hilos = new Ingreso[5];

        hilos[0] = new Ingreso(cuenta, "Ana", 100);
        hilos[1] = new Ingreso(cuenta, "Luis", 200);
        hilos[2] = new Ingreso(cuenta, "Marta", 300);
        hilos[3] = new Ingreso(cuenta, "Pablo", 400);
        hilos[4] = new Ingreso(cuenta, "Sara", 500);

        for (int i = 0; i < hilos.length; i++) {
            hilos[i].start();
        }

        try {
            for (int i = 0; i < hilos.length; i++) {
                hilos[i].join();
            }
        } catch (InterruptedException e) {
            System.out.println("Se interrumpió la espera.");
            return;
        }

        try {
            System.out.println("Saldo final: " + cuenta.getSaldo());
        } catch (InterruptedException e) {
            System.out.println("Se interrumpió la lectura.");
        }

        // Con synchronized, el saldo final esperado es 2500.
        // Para probar FR4, quita synchronized de los tres métodos.
    }
}

class CuentaCorriente {
    private double saldo;

    public CuentaCorriente(double saldoInicial) {
        saldo = saldoInicial;
    }

    public synchronized double getSaldo() throws InterruptedException {
        dormir();
        return saldo;
    }

    public synchronized void setSaldo(double nuevoSaldo)
            throws InterruptedException {
        dormir();
        saldo = nuevoSaldo;
    }

    public synchronized void ingresar(double cantidad, String nombre)
            throws InterruptedException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }

        double saldoAnterior = getSaldo();
        double saldoFinal = saldoAnterior + cantidad;
        setSaldo(saldoFinal);

        System.out.println(nombre + " ingresa " + cantidad
                + ". Saldo anterior: " + saldoAnterior
                + ". Saldo final: " + saldoFinal);
    }

    private void dormir() throws InterruptedException {
        long tiempo = (long) (Math.random() * 1751) + 250;
        Thread.sleep(tiempo);
    }
}

class Ingreso extends Thread {
    private CuentaCorriente cuenta;
    private String nombre;
    private double cantidad;

    public Ingreso(CuentaCorriente cuenta, String nombre, double cantidad) {
        this.cuenta = cuenta;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public void run() {
        try {
            cuenta.ingresar(cantidad, nombre);
        } catch (InterruptedException e) {
            System.out.println("Se interrumpió el ingreso de " + nombre + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/*
 * Con synchronized, los ingresos se realizan uno detrás de otro.
 * Sin synchronized, dos hilos pueden modificar el saldo a la vez
 * y el resultado final puede ser distinto de 2500.
 */