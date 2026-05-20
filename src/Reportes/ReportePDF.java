package Reportes;

public class ReportePDF extends Reporte {

    @Override
    public String generarContenido() {
        return "este es un reporte en pdf";
    }

    @Override
    public String getDecorators() {
        return " ";
    }

}
