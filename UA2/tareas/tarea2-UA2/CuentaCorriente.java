
/*Clase donde estan los metodos de la cuenta corriente.
*Metodos: Constructor, getter, setter
*Metodo Principal: Añadir saldo a la cuenta.
*Los metodos construcotr, getter y setter duermen en un intervalo aleatorio entre 0.25 y 2 segundos.
*/
public class CuentaCorriente {
    //ATRIBUTOS
    private double saldo = 1000;
    int tiempo = (int) (Math.random()*1751) + 250;
    //CONSTRUCTOR
    public CuentaCorriente(double saldo) {
        try{
            Thread.sleep(tiempo);

        }catch(InterruptedException e){
           Thread.currentThread().interrupt();
        }

        this.saldo = saldo;
    }
    //GETTERS Y SETTERS

    public double getSaldo() {
        try{
            Thread.sleep(tiempo);

        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        return saldo;
    }

    public void setSaldo(double saldo) {
        try{
            Thread.sleep(tiempo);

        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        this.saldo = saldo;
    }
    //METODO PRINCIPAL
    public synchronized void añadirSaldo(double cantidad, String persona){
        System.out.println("Saldo previo antes de que: " + persona + " ingrese " + cantidad + "€: " + saldo + "€" );
        setSaldo(getSaldo() + cantidad);
        System.out.println(persona + " va a ingresar: " + cantidad + "€");
        System.out.println("Saldo final: " + saldo + "€");

    }
}
