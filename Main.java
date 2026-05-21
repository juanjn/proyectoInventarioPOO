import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DepartamentoSistemas sistemas = new DepartamentoSistemas();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== SISTEMA DE INVENTARIOS =====");
            System.out.println("1. Registrar activo");
            System.out.println("2. Asignar activo a empleado");
            System.out.println("3. Generar reporte");
            System.out.println("4. Consultar historial");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Código inventario: ");
                    String codigo = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    ActivoFijo activo = new Computadora(
                            codigo, marca, modelo,
                            EstadoActivo.DISPONIBLE, LocalDate.now(),
                            "Intel i5", 8, "512GB SSD", "Windows 11"
                    );
                    sistemas.registrarActivo(activo);
                    System.out.println("✅ Activo registrado.");
                    break;

                case 2:
                    System.out.print("ID empleado: ");
                    String idEmpleado = sc.nextLine();
                    System.out.print("Nombre empleado: ");
                    String nombre = sc.nextLine();
                    Empleado empleado = new Empleado(idEmpleado, nombre, "Analista");
                    System.out.print("Código inventario del activo: ");
                    String codigoAsignar = sc.nextLine();
                    ActivoFijo activoAsignar = sistemas.buscarActivo(codigoAsignar);
                    if (activoAsignar != null) {
                        sistemas.asignarActivo(activoAsignar, empleado);
                        System.out.println("✅ Activo asignado.");
                    } else {
                        System.out.println("⚠️ Activo no encontrado.");
                    }
                    break;

                case 3:
                    Reporte reporte = sistemas.generarReporteInventario("General");
                    System.out.println("📄 Reporte generado: " + reporte.getContenido());
                    break;

                case 4:
                    System.out.print("Código inventario: ");
                    String codigoHistorial = sc.nextLine();
                    sistemas.consultarHistorial(codigoHistorial);
                    break;

                case 5:
                    salir = true;
                    System.out.println("👋 Saliendo...");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida.");
            }
        }
        sc.close();
    }
}

