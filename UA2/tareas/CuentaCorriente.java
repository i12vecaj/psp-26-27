public class CuentaCorriente {

    private double saldo;

    public CuentaCorriente(double saldoInicial) {
        saldo = saldoInicial;
    }

    public void setSaldo(double saldo) {
        int tiempo = (int) (Math.random() * 1751) + 250;
        try {
            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldo;
    }

    public double getSaldo() {
        int tiempo = (int) (Math.random() * 1751) + 250;
        try {
            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return saldo;
    }

    public synchronized void ingresar(double cantidad, String persona) {
        double saldoAnterior = saldo;
        saldo = saldo + cantidad;
        System.out.println("Saldo anterior: " + saldoAnterior);
        System.out.println("Cantidad ingresada: " + cantidad);
        System.out.println("Saldo final: " + saldo);
        System.out.println("Persona: " + persona);
    }
}