import java.time.LocalDate;

public class Asignacion {
    private String idAsignacion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivo;
    private ActivoFijo activo;
    private Empleado empleado;

    public Asignacion(String idAsignacion, ActivoFijo activo, Empleado empleado) {
        this.idAsignacion = idAsignacion;
        this.activo = activo;
        this.empleado = empleado;
        this.fechaInicio = LocalDate.now();
    }

    public void finalizarAsignacion() {
        this.fechaFin = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Asignación " + idAsignacion + " → " + empleado.getNombre() + " con activo " + activo.getCodigoInventario();
    }
}

