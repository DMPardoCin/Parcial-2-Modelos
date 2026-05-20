package Decoradores;

import Reportes.Reporte;

public class EncabezadoDecorador extends ReporteDecorador{

    public EncabezadoDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido();
    }

    @Override
    public String getDecorators() {
        return "Encabezado, "+reporte.getDecorators();
    }
    

}
