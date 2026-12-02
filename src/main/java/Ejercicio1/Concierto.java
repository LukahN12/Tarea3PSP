package Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Concierto {
    private static int aforoInicial;
    private static int entradasVendidas;
    static List<Entrada> listaVentas = new ArrayList<>();

    public Concierto() {
        aforoInicial = 15;
        entradasVendidas = 1;
    }

    public static List<Entrada> venderEntradas(Cliente cliente, String taquilla){
        List<Entrada> listaNuevasVentas = new ArrayList<>();
        if (aforoInicial >= (entradasVendidas + cliente.getCantidadEntradas())){
            System.out.println("Entrada creada");
            listaVentas.add(new Entrada(entradasVendidas, cliente.getNombre(),taquilla));
            listaNuevasVentas.add(new Entrada(entradasVendidas, cliente.getNombre(),taquilla));
        }
        return listaNuevasVentas;
    }

    public int getAforoInicial() {
        return aforoInicial;
    }

    public void setAforoInicial(int aforoInicial) {
        this.aforoInicial = aforoInicial;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public void setEntradasVendidas(int entradasVendidas) {
        this.entradasVendidas = entradasVendidas;
    }
}
