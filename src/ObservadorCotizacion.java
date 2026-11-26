public interface ObservadorCotizacion {
    void alCambiarCotizacion(String simbolo, double precioActual, double variacionPorcentual);
}