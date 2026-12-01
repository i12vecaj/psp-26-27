// FR3 - Comparar los tiempos

// Cuenta los mismos ficheros primero de forma secuencial (FR1) y después
// con un hilo por fichero (FR2) y saca los dos tiempos y la diferencia.

// Ficheros que he usado (novelas en español de Project Gutenberg):
// FortunataYJacinta.txt de Galdós con 2.303.015 caracteres y LaRegenta.txt
// de Clarín con 1.840.161, las dos grandes para que se note algo el tiempo.

// Tiempos que me han salido con este programa:
// Secuencial: 108 ms, 125 ms y 100 ms
// Concurrente: 49 ms, 57 ms y 50 ms
// Ejecutando cada programa por separado también gana el concurrente:
// 101 frente a 66 ms, 107 frente a 80 ms y 109 frente a 102 ms.

// Diferencias entre el FR1 y el FR2

// FR1 (secuencial): los ficheros se cuentan de uno en uno, hasta que no
// acaba Fortunata y Jacinta no empieza La Regenta, así que el tiempo total
// es la suma de lo que tarda cada uno. Los resultados salen siempre en el
// mismo orden que los argumentos.

// FR2 (concurrente): hay un hilo para cada fichero y los dos cuentan a la vez,
// por eso tarda menos. El tiempo se parece a lo que tarda Fortunata y Jacinta
// que es el más grande y el último hilo en acabar. Los resultados salen en el
// orden en que acaban los hilos, primero La Regenta aunque en los argumentos
// esté la segunda.

// En los dos sale el mismo número de caracteres porque cada hilo tiene su
// propio fichero y no comparten datos, no pasa como en la tarea de la cuenta
// corriente que todos usaban el mismo saldo.
// La mejora cambia en cada ejecución porque crear los hilos también tarda y
// los dos leen del mismo disco. Además en este programa el concurrente va el
// segundo y Java ya ha "calentado" de la primera vuelta, eso también le
// ayuda un poco y por eso aquí la diferencia es mayor que por separado.

public class CompararTiempos {

    public static void main(String[] args) {
        System.out.println("--- Ejecución secuencial ---");
        long tiempoSecuencial = ContadorSecuencial.ejecutar(args);
        if (tiempoSecuencial < 0) {
            return;
        }

        System.out.println();
        System.out.println("--- Ejecución concurrente ---");
        long tiempoConcurrente = ContadorConcurrente.ejecutar(args);
        if (tiempoConcurrente < 0) {
            return;
        }

        System.out.println();
        System.out.println("Tiempo secuencial:  " + tiempoSecuencial + " ms");
        System.out.println("Tiempo concurrente: " + tiempoConcurrente + " ms");
        System.out.println("Diferencia:         " + (tiempoSecuencial - tiempoConcurrente) + " ms");
    }
}
