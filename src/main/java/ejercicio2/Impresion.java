package ejercicio2;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class Impresion implements Callable<Justificante> {

    private final Encargo encargo;
    private Integer contador;

    public Impresion(Encargo encargo, Integer contador) {
        Objects.requireNonNull(encargo,"El encargo no puede ser nulo");
        Objects.requireNonNull(contador,"El contador no puede ser nulo");
        this.encargo = encargo;
        this.contador = contador;
    }

    public Justificante call() throws InterruptedException {
        Thread.sleep(500);

        int importe = encargo.getNumeroFotografias() * encargo.getPrecioFotografia();

        Justificante justificante = new Justificante(encargo.getIdentificador(), importe, Thread.currentThread().getName());

        contador++;
        return justificante;
    }

    public Integer getContador() {
        return contador;
    }

    public void setContador(Integer contador) {
        this.contador = contador;
    }
}
