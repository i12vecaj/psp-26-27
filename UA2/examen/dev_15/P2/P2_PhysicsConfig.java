/** P2 (enunciado): la consola de código escribe y el hilo del juego lee. */
class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    // La consola de código llama a este método al pulsar ENTER
    // b) synchronized, y c) con bloque synchronized(this) que es lo mismo
    public void aplicar(float g, float v, float s) {
        synchronized (this) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
        }
    }

    // El hilo del juego lo llama en cada fotograma (60 veces por segundo)
    // b) tb synchronized para que no lea a medias
    public synchronized String leer() {
        return gravedad + " / " + velocidad + " / " + fuerzaSalto;
    }
}
