package Ejercicio1;

import java.util.List;

public class Taquilla implements Runnable{
    private String nombreTaquilla;
    private List<Cliente> clienteCola;

    public Taquilla(String nombreTaquilla, List<Cliente> clienteCola, Concierto concierto) {
        this.nombreTaquilla = nombreTaquilla;
        this.clienteCola = clienteCola;
    }

    public void atenderColaLambda() {
        Runnable runnable = () -> {
            Thread hiloActual = Thread.currentThread();
            String nombreCliente;
            int cantidadEntradas;
            String nombreHilo = hiloActual.getName();

            try {

                Thread.sleep(1000);
                Concierto.venderEntradas();


            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        };
    }

    @Override
    public void run() {
        Thread hiloActual = Thread.currentThread();
        String nombreCliente;
        int cantidadEntradas;
        String nombreHilo = hiloActual.getName();

        System.out.println("[2]Saludos desde un hilo lambda Runnable");

        //Para usar los métodos básicos de Thread (getName, setName, ...) debemos obtener el objeto Thread
        //asociado al hilo.
        System.out.println("[2]Mi nombre inicial es:"+Thread.currentThread().getName());

        //Modificamos el nombre del hilo
        Thread.currentThread().setName("Hilo con expresión lambda");
        System.out.println("[2]Mi nombre tras la modificación realizada es: " + Thread.currentThread().getName()+"\n");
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
