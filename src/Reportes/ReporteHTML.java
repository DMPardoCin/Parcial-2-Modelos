package Reportes;

public class ReporteHTML extends Reporte {

    
    @Override
    public String generarContenido() {
        return "este es un reporte en html";
    }

    @Override
    public String getDecorators() {
        return " ";
    }
}
