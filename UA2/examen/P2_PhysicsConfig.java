package UA2;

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

    // El hilo del juego lo llama en cada fotograma
    public synchronized String leer() {
        return gravedad + " / " + velocidad + " / " + fuerzaSalto;
    }
}

//Pregunta a) Si se llama a leer mientras se está ejecutando aplicar puede que al clase leer se salte algun dato,
//como puede ser velocidad o fuerzaSalto.
