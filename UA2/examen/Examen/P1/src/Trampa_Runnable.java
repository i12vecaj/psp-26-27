class Contador_Runnable {
    private int caidas = 0;

    public void registrarCaida() {
        caidas++;
    }

    public int getCaidas() {
        return caidas;
    }
}

class Trampa_Runnable implements Runnable{

    private final Contador_Runnable contador;

    public Trampa_Runnable(Contador_Runnable contador) {
        this.contador = contador;

    }

    @Override
    public void run(){
        for(int i=0; i<1000; i++){
            contador.registrarCaida();
        }
    }

}

class P1_trampas_runnable{
    static void main(String[] args) {
        Contador_Runnable contador=new Contador_Runnable();
        Thread hilo=new Thread(new Trampa_Runnable(contador));
        for (int i = 0; i < 5; i++) {
            hilo.run();
        }
        System.out.println("El conjunto de caidas son: "+ contador.getCaidas());
    }
}
