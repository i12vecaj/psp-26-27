/** P2 (enunciado): la consola de código escribe y el hilo del juego lee. */
class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    // La consola de código llama a este método al pulsar ENTER
    public synchronized void aplicar(float g, float v, float s) {
        gravedad = g;
        velocidad = v;
        fuerzaSalto = s;
    }

    // El hilo del juego lo llama en cada fotograma (60 veces por segundo)
    public synchronized String leer() {
        return gravedad + " / " + velocidad + " / " + fuerzaSalto;
    }
}

// a) (0,5 puntos) Si el hilo del juego llama a leer() justo mientras la consola ejecuta aplicar(),
// ¿qué problema puede ocurrir con los valores leídos?
//Que no sigan el orden establecido y de errores.
//b) (0,7 puntos) Corrige la clase usando synchronized. Explica por qué también hay que sincronizar leer()
// y no solo aplicar().
//Porque el monitor utiliza synchronized para coordinar los hilos por lo cual hay que usarlo en ambas clases
//porque si no solo podrá coordinar y monitorizar la única clase que tenga el synchronized.
//c) (0,4 puntos) Reescribe el cuerpo de aplicar() usando un bloque synchronized
// equivalente al método sincronizado.
//
//d) (0,4 puntos) Un compañero crea un new PhysicsConfig() dentro de la
//consola y otro new PhysicsConfig() dentro del hilo del juego. ¿Protege synchronized en ese caso?
//Justifícalo con el concepto de monitor.
//Si, lo protege, ya que synchronized marca una sección crítica para que un hilo pueda entrar a la vez.