import java.util.List;

public class Empresa {
    private String nombre;
    private String ruc;
    private List<Departamento> departamentos;
    private List<Empleado> empleados;

    public Empresa(String nombre, String ruc) {
        this.nombre = nombre;
        this.ruc = ruc;
    }

    public List<Departamento> obtenerDepartamentos() {
        return departamentos;
    }

    public List<Empleado> obtenerEmpleados() {
        return empleados;
    }
}
