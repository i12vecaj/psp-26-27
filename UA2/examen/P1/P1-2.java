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