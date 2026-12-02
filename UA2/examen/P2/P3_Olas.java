/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas extends Thread {
    public static void main(String[] args) throws InterruptedException {
         P3_Olas h1 = new P3_Olas("Sonido");

         h1.setPriority(MAX_PRIORITY);
        // 1) crea y lanza un hilo con tu tarea Olas
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        System.out.println("Fin del programa");
    }

    private P3_Olas(String sonido) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


}
