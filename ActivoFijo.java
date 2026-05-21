import java.time.LocalDate;

public abstract class ActivoFijo {
    private String codigoInventario;
    private String marca;
    private String modelo;
    private EstadoActivo estado;
    private LocalDate fechaCompra;

    public ActivoFijo(String codigoInventario, String marca, String modelo, EstadoActivo estado, LocalDate fechaCompra) {
        this.codigoInventario = codigoInventario;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.fechaCompra = fechaCompra;
    }

    public void setEstado(EstadoActivo estado) {
        this.estado = estado;
    }

    public String getCodigoInventario() { return codigoInventario; }

    @Override
    public String toString() {
        return codigoInventario + " - " + marca + " " + modelo + " (" + estado + ")";
    }
}

