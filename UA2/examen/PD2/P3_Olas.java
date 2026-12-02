package pd3;

import javax.xml.transform.Transformer;

/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {

    public static void main(String[] args) throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        // a) Aunque añadamos la maxima prioridad no garantiza que vayamos a ser los primeros, ya que depende de muchos factores
        //    carga del sistema, y otros.
        Thread sonido = new Thread();
        sonido.setPriority(10);
        sonido.start();
        // b)
        boolean flag = true;
        Olas o = new Olas(flag);
        Thread ola = new Thread(o);
        System.out.println("Estado: "+ola.getState());
        ola.start();
        System.out.println("Estado: "+ola.getState());
        Thread.sleep(1000);
        o.setFlag(Thread.interrupted());
        System.out.println("Estado: "+ola.getState());
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        System.out.println("Fin del programa");
    }


    static class Olas implements Runnable{

        private boolean flag = true;

        public Olas(boolean flag) {
            this.flag = flag;
        }

        public void setFlag(boolean flag) {
            this.flag = flag;
        }

        @Override
        public void run() {
            try {
                    while (flag == true) {
                        System.out.println("ola");
                        Thread.sleep(300);
                    }
            } catch (InterruptedException e) {
                System.out.println("HA OCURRIDO UNA EXCEPCIÓN");
            }

            System.out.println("FIN HILO" );
        }
    }

}