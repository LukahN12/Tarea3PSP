package Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Concierto {
    private int aforoInicial;
    static List<Entrada> listaVentas = new ArrayList<>();

    public Concierto(int aforo) {
        if (aforo <= 0){
            throw new IllegalArgumentException("El aforo de un concierto no puede ser igual o menos a 0");
        }
        this.aforoInicial = aforo;
    }

    public synchronized List<Entrada> venderEntradas(Cliente cliente, String taquilla){
        List<Entrada> listaNuevasVentas = new ArrayList<>();
        int disponible = aforoInicial - listaVentas.size();
        if (cliente.getNumeroEntradas() <= disponible){
            for (int i = 1; i <= cliente.getNumeroEntradas();i++){
                Entrada entrada = new Entrada(listaVentas.size() + 1, cliente.getNombre(),taquilla);
                listaNuevasVentas.add(entrada);
                listaVentas.add(entrada);
            }
        }
        return listaNuevasVentas;
    }
    public synchronized int getAforo() {
        return aforoInicial;
    }

    public synchronized List<Entrada> getEntradasVendidas() {
        return List.copyOf(listaVentas);
    }

    public synchronized int getTotalEntradasVendidas() {
        return listaVentas.size();
    }

    public synchronized int getEspaciosLibres() {
        return aforoInicial - listaVentas.size();
    }
}
