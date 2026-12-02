package Ejercicio1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Principal {

    static Cliente cliente1 = new Cliente("Alberto Perdandez", 2);
    static Cliente cliente2 = new Cliente("Pablito Pablitez", 4);
    static Cliente cliente3 = new Cliente("Antonela", 9);
    static Cliente cliente4 = new Cliente("Ñakrias",1);
    static Cliente cliente5 = new Cliente("Alberto Perdandez", 2);
    static Cliente cliente6 = new Cliente("Pablito Pablitez", 4);
    static Cliente cliente7 = new Cliente("Antonela", 9);
    static Cliente cliente8 = new Cliente("Ñakrias",1);
    static Cliente cliente9 = new Cliente("Ñakrias",1);
    static Cliente cliente10 = new Cliente("Antonela", 9);
    static Cliente cliente11 = new Cliente("Ñakrias",1);
    static Cliente cliente12 = new Cliente("Ñakrias",1);

    static Concierto concierto = new Concierto(15, 0);


    static List<Cliente> colaClientesTaquilla1 = new ArrayList<>();
    static List<Cliente> colaClientesTaquilla2 = new ArrayList<>();
    static List<Cliente> colaClientesTaquilla3 = new ArrayList<>();

    static void main() {
        Queue<String> pizzasTerminadas = new LinkedList<>();
        final int CAPACIDAD_MAXIMA = 3;

        // SEMÁFOROS
        // 1. Controla el espacio. Empieza con 3 permisos (hay 3 huecos).
        Semaphore taquillaSemaforo = new Semaphore(CAPACIDAD_MAXIMA,true);

        // Un objeto extra para asegurar que nadie toque la lista a la vez (Mutex)
        // Esto es necesario porque LinkedList no es Thread-Safe por sí misma
        Object cerrojoTaquilla = new Object();

        inicializarListas();

        Taquilla taquilla1 = new Taquilla("Taquilla1",colaClientesTaquilla1,concierto);
        Taquilla taquilla2 = new Taquilla("Taquilla2",colaClientesTaquilla2,concierto);
        Taquilla taquilla3 = new Taquilla("Taquilla3",colaClientesTaquilla3,concierto);

        Thread Cliente1Thread = new Thread(() -> {
            int idPizza = 1;
            while (true) {
                try {
                    // A. ¿Hay espacio para cocinar?
                    // Si es 0, el pizzero se duerme esperando hueco.
                    taquillaSemaforo.acquire();



                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                    System.out.println("El pizzero ha sido interrumpido.");
                    Thread.currentThread().interrupt();
                } finally {
                    taquillaSemaforo.release();

                }
            }
        });
    }

    private static void inicializarListas(){
        colaClientesTaquilla1.add(cliente1);
        colaClientesTaquilla1.add(cliente2);
        colaClientesTaquilla1.add(cliente3);
        colaClientesTaquilla1.add(cliente4);

        colaClientesTaquilla2.add(cliente5);
        colaClientesTaquilla2.add(cliente6);
        colaClientesTaquilla2.add(cliente7);
        colaClientesTaquilla2.add(cliente8);

        colaClientesTaquilla3.add(cliente9);
        colaClientesTaquilla3.add(cliente10);
        colaClientesTaquilla3.add(cliente11);
        colaClientesTaquilla3.add(cliente12);
    }
}
