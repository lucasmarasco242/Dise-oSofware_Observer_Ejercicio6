public class Main {
    public static void main(String[] args) {
        CotizacionAccion accion = new CotizacionAccion("AAPL", 100.0);

        ObservadorCotizacion grafico = new PanelGrafico();
        ObservadorCotizacion tabla = new PanelResumen();
        ObservadorCotizacion alerta = new AlertaVolatilidad(5.0);

        accion.suscribir(grafico);
        accion.suscribir(tabla);
        accion.suscribir(alerta);

        accion.actualizarPrecio(102.0);
        accion.actualizarPrecio(108.5);
    }
}