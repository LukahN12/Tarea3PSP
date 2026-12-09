package Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws InterruptedException {

        Concierto concierto = new Concierto(10);

        List<Cliente> cola1 = new ArrayList<>();
        List<Cliente> cola2 = new ArrayList<>();
        List<Cliente> cola3 = new ArrayList<>();

        cola1.add(new Cliente("Ana", 3));
        cola1.add(new Cliente("Luis", 2));
        cola2.add(new Cliente("Marta", 4));
        cola2.add(new Cliente("Pablo", 1));
        cola3.add(new Cliente("Sara", 2));
        cola3.add(new Cliente("Juan", 3));

        TaquillaRunnable t1 = new TaquillaRunnable("Taquilla Runnable", cola1, concierto);
        TaquillaRunnable t2 = new TaquillaRunnable("Taquilla Lambda", cola2, concierto);
        TaquillaRunnable t3 = new TaquillaRunnable("Taquilla Hilo", cola3, concierto);

        Thread hilo1 = new Thread(t1); // Asi se hace con runnables
        hilo1.setName("Hilo 1");

        Runnable tarea2 = t2::atenderCola; // asi se hace con lambdas
        Thread hilo2 = new Thread(tarea2, "Hilo 2");

        Thread hilo3 = new Thread(new TaquillaHilo(t3), "Hilo 3");


        hilo1.start();
        hilo2.start();
        hilo3.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();

        System.out.println();
        System.out.println("===== INFORME FINAL =====");
        for (Entrada e : concierto.getEntradasVendidas()) {
            System.out.println("Entrada " + e.getNumero()
                    + " - " + e.getNombreCliente()
                    + " - " + e.getTaquilla());
        }
        System.out.println("Total vendidas: " + concierto.getTotalEntradasVendidas());
        System.out.println("Localidades restantes: " + concierto.getEspaciosLibres());
    }
}
