package Ejercicio1;

public class TaquillaHilo extends Thread{
    private final TaquillaRunnable taquilla;

    public TaquillaHilo(TaquillaRunnable taquilla) {
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}
