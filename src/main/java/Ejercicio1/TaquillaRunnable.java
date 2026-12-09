package Ejercicio1;

import java.util.List;

public class TaquillaRunnable implements Runnable{
    private String nombreTaquilla;
    private List<Cliente> clienteCola;
    private Concierto concierto;

    public TaquillaRunnable(String nombreTaquilla, List<Cliente> clienteCola, Concierto concierto) {
        if (nombreTaquilla == null || nombreTaquilla.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (clienteCola == null) {
            throw new IllegalArgumentException("La cola es obligatoria");
        }
        if (concierto == null) {
            throw new IllegalArgumentException("El concierto es obligatorio");
        }
        this.nombreTaquilla = nombreTaquilla;
        this.clienteCola = clienteCola;
        this.concierto = concierto;
    }

    public void atenderColaLambda() {
        Runnable runnable = () -> {
            for (Cliente cliente : clienteCola){
                System.out.print("Nombre del hilo: " + Thread.currentThread().getName());
                System.out.print("Nombre del cliente: " + cliente.getNombre());
                System.out.print("Cantidad de entradas solicitadas: " + cliente.getNumeroEntradas());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Hilo interrumpido: " + e.getMessage());
                }

                List<Entrada> vendidas = concierto.venderEntradas(cliente,getNombreTaquilla());

                if (vendidas.isEmpty()){
                    System.out.println("Las entradas no se han podido vender");
                    System.out.println("Quedan: " + concierto.getEspaciosLibres() + " espacios disponibles");
                } else {
                    System.out.println("Se han vendido las entradas con exito");
                    System.out.println("Se han vendido: " + vendidas.size() + " entradas");
                }
            }
        };
    }

    public void atenderCola() {
        for (Cliente cliente : getClienteCola()){
            System.out.println("Nombre del hilo: " + Thread.currentThread().getName());
            System.out.println("Nombre del cliente: " + cliente.getNombre());
            System.out.println("Nombre de la taquilla: Runnable");
            System.out.println("Cantidad de entradas solicitadas: " + cliente.getNumeroEntradas());

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Hilo interrumpido: " + e.getMessage());
            }

            List<Entrada> vendidas = concierto.venderEntradas(cliente,getNombreTaquilla());

            if (vendidas.isEmpty()){
                System.out.println("Las entradas no se han podido vender");
                System.out.println("Quedan: " + concierto.getEspaciosLibres() + " espacios disponibles");
            } else {
                System.out.println("Se han vendido las entradas con exito");
                System.out.println("Se han vendido: " + vendidas.size() + " entradas");
            }
        }
    }

    @Override
    public void run() {
        atenderCola();
    }

    public String getNombreTaquilla() {
        return nombreTaquilla;
    }

    public void setNombreTaquilla(String nombreTaquilla) {
        this.nombreTaquilla = nombreTaquilla;
    }

    public List<Cliente> getClienteCola() {
        return clienteCola;
    }

    public void setClienteCola(List<Cliente> clienteCola) {
        this.clienteCola = clienteCola;
    }
}
