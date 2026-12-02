

class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    //la consola de código llama a este metodo al pulsar enter
    public synchronized void aplicar(float g, float v, float s) {
        synchronized (this) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
        }
    }

    //el hio del juego lo llama en cda fotogramma
    public synchronized String leer() {
        return gravedad + " / " + valocidad + " / " + fuerzaSalto;}
}