import ConfiguracionSistema.ConfiguracionSistema;
import Decoradores.EncabezadoDecorador;
import Decoradores.MarcaDeAguaDecorador;
import Decoradores.PieDePaginaDecorador;
import Reportes.Reporte;
import Reportes.ReporteFactory;

public class App {
    public static void main(String[] args) throws Exception {
        //punto 1
        ReporteFactory factory=new ReporteFactory();    
        Reporte reporte=factory.crearReporte("PDF"); //creacion del reporte a travez del factory
        System.out.println(reporte.generarContenido());

        //punto 2
        reporte=new EncabezadoDecorador(reporte);
        System.out.println("el reporte tiene las siguientes caracteristicas:"+reporte.getDecorators());
        reporte=new PieDePaginaDecorador(reporte);
        System.out.println("el reporte tiene las siguientes caracteristicas:"+reporte.getDecorators());

        //punto 3
        //crear un reporte con formato por defecto
        Reporte reporte2=factory.crearReporte();
        System.out.println(reporte2.generarContenido());
        ConfiguracionSistema configuracionSistema=null;
        configuracionSistema=configuracionSistema.getInstance();
        configuracionSistema.setMostrarMarcaAgua(false);
        reporte=new MarcaDeAguaDecorador(reporte);
        System.out.println("el reporte tiene las siguientes caracteristicas:"+reporte.getDecorators());

        

    }
}
