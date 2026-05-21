import java.util.List;

public class Departamento {
    private String nombre;
    private List<Empleado> empleados;

    public Departamento(String nombre) {
        this.nombre = nombre;
    }

    public List<Empleado> obtenerEmpleados() {
        return empleados;
    }
}

