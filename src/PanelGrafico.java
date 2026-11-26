public class PanelGrafico implements ObservadorCotizacion {
    public void alCambiarCotizacion(String simbolo, double precioActual, double variacionPorcentual) {
        System.out.println("[GRAFICO] " + simbolo + " -> Precio: $" + precioActual + " (" + variacionPorcentual + "%)");
    }
}