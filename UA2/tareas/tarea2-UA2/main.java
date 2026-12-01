public class main {
    static void main() throws InterruptedException {
        CuentaCorriente cuenta1 = new CuentaCorriente(1000);
        System.out.println(cuenta1.getSaldo());
        ClaseExtiendeThread h1 = new ClaseExtiendeThread(cuenta1,300,"Ian");
        ClaseExtiendeThread h2 = new ClaseExtiendeThread(cuenta1,300,"Pablo");
        ClaseExtiendeThread h3 = new ClaseExtiendeThread(cuenta1,300,"Jose");
        h1.start();
        h2.start();
        h3.start();
        h1.join();
        h2.join();
        h3.join();

    }
}

/*
* Comprueba ahora los resultados quitando el modificador synchronized del
* método de la clase CuentaCorriente y del método que
* permite añadir saldo. ¿Cuál es la diferencia? ¿Por qué el resultado obtenido difiere respecto al apartado 3?
*
* Sin el syncroniced, todos acceden al mismo dato a la vez, por lo que solo se actualiza el valor para cada hilo. Si estuviesen
* sincronizados, cada uno esperaria a que el hilo anterior termine de actualizar el dato.
* */