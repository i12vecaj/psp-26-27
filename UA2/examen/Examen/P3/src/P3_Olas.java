/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {
        Thread sonido=new Thread();
        sonido.setPriority(10);

        Olas ola=new Olas();
        Thread hilo=new Thread(new Olas());
        System.out.println(hilo.getState());
        hilo.start();
        System.out.println(hilo.getState());
        hilo.join();
        System.out.println(hilo.getState());
        System.out.println("Fin del programa");

    }
}
