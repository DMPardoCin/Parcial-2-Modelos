package Reportes;

import ConfiguracionSistema.ConfiguracionSistema;

public class ReporteFactory {

    private ConfiguracionSistema configuracion;

    public Reporte crearReporte(String tipo) {
        Reporte reporte;
        if (tipo.equals("PDF")) {
            reporte = new ReportePDF();
        } else if (tipo.equals("Excel")) {
            reporte = new ReporteExcel();
        } else if (tipo.equals("HTML")) {
            reporte = new ReporteHTML();
        } else {
            System.out.println("tipo no valido");
            return null;
        }
        return reporte;
    }

    public Reporte crearReporte() {
        // polimorfismo para crear un reporte por defecto
        // utilizando la instancia de configuracion
        Reporte reporteDefecto;
        configuracion = configuracion.getInstance();

        reporteDefecto = crearReporte(configuracion.getFormatoPorDefecto());

        return reporteDefecto;
    }
}
