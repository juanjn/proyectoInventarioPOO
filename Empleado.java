public class Empleado {
    private String idEmpleado;
    private String nombre;
    private String puesto;

    public Empleado(String idEmpleado, String nombre, String puesto) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.puesto = puesto;
    }

    public String getIdEmpleado() { return idEmpleado; }
    public String getNombre() { return nombre; }
}


