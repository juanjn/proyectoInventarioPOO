
public interface GestionInventario {
    void registrarActivo(ActivoFijo activo);
    void asignarActivo(ActivoFijo activo, Empleado empleado);
    Reporte generarReporteInventario(String tipo);
}



