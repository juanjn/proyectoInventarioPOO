import java.time.LocalDateTime;

public class Reporte {
    private String idReporte;
    private LocalDateTime fechaGeneracion;
    private String contenido;

    public Reporte(String idReporte, String contenido) {
        this.idReporte = idReporte;
        this.contenido = contenido;
        this.fechaGeneracion = LocalDateTime.now();
    }

    public String getContenido() { return contenido; }

    public void exportarPDF() {
        System.out.println("Exportando reporte " + idReporte + " a PDF...");
    }
}

