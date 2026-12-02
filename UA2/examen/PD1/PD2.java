package pd2;

import java.util.Objects;

/** P2 (enunciado): la consola de código escribe y el hilo del juego lee. */
class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;
    final Object llave = new Object();

    // La consola de código llama a este método al pulsar ENTER
    public synchronized void aplicar(float g, float v, float s) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
    }

    // El hilo del juego lo llama en cada fotograma (60 veces por segundo)
    public String leer() {
        synchronized (llave) {
            return gravedad + " / " + velocidad + " / " + fuerzaSalto;
        }
    }


// a) Si el hilo del juego llama a ambos metodos a la vez puede leer los valores anteriores, añadirlos pulsando enter
//    Y que no lea los valores correctos añadidos para aplicar.
// b) Tenemos que añadir a ambos metodos el modo de sincronizacion para que no se puedan realizar a la vez
//    ademas vamos a nombrar a un objeto llave para que el testigo solo pueda estar en una a la vez
//    de esta manera si un hilo quiere leer y otro escribir leer obtendra el testigo y no se podra escribir a la vez
// c) (Actualizado)
// d) Si, la llave es comun para toda la clase, da igual el objeto que la quiera cojer, tendra que respetarla, pero
//    seria mas sencillo si tuviesemos la posbilidad de añadirlo en la propia instanciacion que se hizo al principio.
}