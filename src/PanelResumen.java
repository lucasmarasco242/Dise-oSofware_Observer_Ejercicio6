public class PanelResumen implements ObservadorCotizacion {
    public void alCambiarCotizacion(String simbolo, double precioActual, double variacionPorcentual) {
        System.out.println("[RESUMEN] " + simbolo + " | Actual: $" + precioActual + " | Variación: " + variacionPorcentual + "%");
    }
}