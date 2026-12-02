/**
 * P2 (enunciado): la consola de código escribe y el hilo del juego lee.
 */
class PhysicsConfig {
    private static final Object CERROJO = new Object();
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    // La consola de código llama a este método al pulsar ENTER
    public void aplicar(float g, float v, float s) {
        synchronized (CERROJO) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
        }
    }

    // El hilo del juego lo llama en cada fotograma (60 veces por segundo)
    public String leer() {
        synchronized (CERROJO) {
        return gravedad + " / " + velocidad + " / " + fuerzaSalto;
    }
    }
}
