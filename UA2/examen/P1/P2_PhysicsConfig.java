/** P2 (enunciado): la consola de código escribe y el hilo del juego lee. */
class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    public void aplicar(float g, float v, float s) {
        synchronized (this) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
        }
    }

    public String leer() {
        synchronized (this) {
            return gravedad + " / " + velocidad + " / " + fuerzaSalto;
        }
    }
}

