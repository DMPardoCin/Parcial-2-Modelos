package Reportes;

public class ReporteExcel extends Reporte {

    
    @Override
    public String generarContenido() {
        return "este es un reporte en excel";
    }

    @Override
    public String getDecorators() {
        return " ";
    }
}
