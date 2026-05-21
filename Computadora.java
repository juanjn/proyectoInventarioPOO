import java.time.LocalDate;

public class Computadora extends ActivoFijo {
    private String procesador;
    private int memoriaRAM;
    private String almacenamiento;
    private String sistemaOperativo;

    public Computadora(String codigoInventario, String marca, String modelo, EstadoActivo estado, LocalDate fechaCompra,
                       String procesador, int memoriaRAM, String almacenamiento, String sistemaOperativo) {
        super(codigoInventario, marca, modelo, estado, fechaCompra);
        this.procesador = procesador;
        this.memoriaRAM = memoriaRAM;
        this.almacenamiento = almacenamiento;
        this.sistemaOperativo = sistemaOperativo;
    }
}

