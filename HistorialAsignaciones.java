import java.util.ArrayList;
import java.util.List;

public class HistorialAsignaciones {
    private List<Asignacion> listaAsignaciones = new ArrayList<>();

    public void registrarNuevaAsignacion(ActivoFijo activo, Empleado empleado) {
        Asignacion asignacion = new Asignacion("A" + (listaAsignaciones.size() + 1), activo, empleado);
        listaAsignaciones.add(asignacion);
    }

    public List<Asignacion> obtenerHistorialPorActivo(String codigoInventario) {
        List<Asignacion> resultado = new ArrayList<>();
        for (Asignacion a : listaAsignaciones) {
            if (a.toString().contains(codigoInventario)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public List<Asignacion> obtenerHistorialPorEmpleado(String idEmpleado) {
        List<Asignacion> resultado = new ArrayList<>();
        for (Asignacion a : listaAsignaciones) {
            if (a.toString().contains(idEmpleado)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public Asignacion obtenerAsignacionActiva(String codigoInventario) {
        return listaAsignaciones.stream().filter(a -> a.toString().contains(codigoInventario)).findFirst().orElse(null);
    }
}

