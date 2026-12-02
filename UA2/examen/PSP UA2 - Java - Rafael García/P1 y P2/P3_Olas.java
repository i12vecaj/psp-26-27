/** P3 (enunciado, parte b): esqueleto del main que se pide completar. */
public class P3_Olas {
    public static void main(String[] args) throws InterruptedException {
        // 1) crea y lanza un hilo con tu tarea Olas
        // 2) espera 1 segundo
        // 3) pídele que se detenga
        // 4) espera a que termine
        System.out.println("Fin del programa");
    }
}

//a) (0,5 puntos) Escribe la línea de código que asigna prioridad máxima a un hilo llamado sonido.
// ¿Garantiza eso que el sonido se ejecute antes que cualquier otro hilo? Razona la respuesta.
//
//b) (1 punto) Escribe una clase Olas que implemente Runnable y que, mientras no se le interrumpa,
// imprima "ola" cada 300 milisegundos. Debe terminar correctamente al recibir la interrupción.
// Después escribe un main que:
//1.  Cree y lance un hilo con la tarea Olas.
//2.  Espere 1 segundo.
//3.  Pida al hilo que se detenga.
//4.  Espere a que termine y muestre "Fin del programa".

//c) (0,5 puntos) Indica el valor de getState() del hilo de Olas en estos tres momentos:
//Momento
//Estado
//Justo después de ejecutar new Thread(new Olas()), antes de start().
//Mientras está ejecutando Thread.sleep(300).
//Después de que run() haya terminado.
//
