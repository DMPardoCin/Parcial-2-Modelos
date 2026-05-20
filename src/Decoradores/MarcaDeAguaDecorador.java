package Decoradores;

import ConfiguracionSistema.ConfiguracionSistema;
import Reportes.Reporte;

public class MarcaDeAguaDecorador extends ReporteDecorador{

    private ConfiguracionSistema configuracionSistema;
    public MarcaDeAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido();
    }

    @Override
    public String getDecorators() {
        configuracionSistema=configuracionSistema.getInstance();
        if(configuracionSistema.isMostrarMarcaAgua()){
           return "Marca de agua(visible), " + reporte.getDecorators(); 
        }else{
            return "Marca de agua(no visible), " + reporte.getDecorators();
        }
    }
}
