package Decoradores;

import Reportes.Reporte;

public abstract class ReporteDecorador extends Reporte{
    protected Reporte reporte;

    public ReporteDecorador(Reporte reporte){
        this.reporte=reporte;
    }
}
