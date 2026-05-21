import java.util.ArrayList;
import java.util.List;

public class DepartamentoSistemas extends Departamento implements GestionInventario {
    private HistorialAsignaciones historial = new HistorialAsignaciones();
    private List<ActivoFijo> activos = new ArrayList<>();

    public DepartamentoSistemas() {
        super("Sistemas");
    }

    @Override
    public void registrarActivo(ActivoFijo activo) {
        activos.add(activo);
    }

    @Override
    public void asignarActivo(ActivoFijo activo, Empleado empleado) {
        historial.registrarNuevaAsignacion(activo, empleado);
        activo.setEstado(EstadoActivo.ASIGNADO);
    }

    @Override
    public Reporte generarReporteInventario(String tipo) {
        return new Reporte("R1", "Reporte de inventario tipo: " + tipo);
    }

    public ActivoFijo buscarActivo(String codigo) {
        return activos.stream().filter(a -> a.getCodigoInventario().equals(codigo)).findFirst().orElse(null);
    }

    public void consultarHistorial(String codigoInventario) {
        List<Asignacion> asignaciones = historial.obtenerHistorialPorActivo(codigoInventario);
        asignaciones.forEach(a -> System.out.println(a));
    }
}

