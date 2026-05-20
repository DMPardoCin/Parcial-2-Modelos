package ConfiguracionSistema;

public class ConfiguracionSistema {

    //esta clase se implementa en MarcaDeAguaDecorador y en ReporteFactory
    private static ConfiguracionSistema configuracionSistema;
    private String directorioSalida;
    private String formatoPorDefecto;
    private boolean  mostrarMarcaAgua;

    private ConfiguracionSistema(){
        directorioSalida="pc";
        formatoPorDefecto="Excel";
        mostrarMarcaAgua=true;
    }

    public static ConfiguracionSistema getInstance(){
        if(configuracionSistema==null){
            configuracionSistema=new ConfiguracionSistema();
            return configuracionSistema;
        }else{
            return configuracionSistema;
        }
    }

    public String getDirectorioSalida() {
        return directorioSalida;
    }

    public void setDirectorioSalida(String directorioSalida) {
        this.directorioSalida = directorioSalida;
    }

    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }

    public void setFormatoPorDefecto(String formatoPorDefecto) {
        this.formatoPorDefecto = formatoPorDefecto;
    }

    public boolean isMostrarMarcaAgua() {
        return mostrarMarcaAgua;
    }

    public void setMostrarMarcaAgua(boolean mostrarMarcaAgua) {
        this.mostrarMarcaAgua = mostrarMarcaAgua;
    }

}
