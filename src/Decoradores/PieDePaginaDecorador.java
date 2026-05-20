package Decoradores;

import Reportes.Reporte;

public class PieDePaginaDecorador extends ReporteDecorador{
    public PieDePaginaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido();
    }

    @Override
    public String getDecorators() {
        return "Pie de Pagina, " + reporte.getDecorators();
    }
}
