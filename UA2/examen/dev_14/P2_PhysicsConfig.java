// P2 PhysicsConfig - Federico Lora

package UA2.examen.dev_14;

import java.awt.desktop.SystemSleepEvent;

// las tres variables fisicas del juego
class PhysicsConfig {
    private float gravedad = 9.8f;
    private float velocidad = 5.0f;
    private float fuerzaSalto = 12.0f;

    // la consola cambia los tres valores juntos
    public void aplicar(float g, float v, float s) {
        synchronized (this) {
            gravedad = g;
            velocidad = v;
            fuerzaSalto = s;
        }
    }

    // el juego lee los tres valores juntos
    public synchronized String leer() {
        return gravedad + " / " + velocidad + " / " + fuerzaSalto;
    }
}
