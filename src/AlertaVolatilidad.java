public class AlertaVolatilidad implements ObservadorCotizacion {
    private double umbralPorcentaje;

    public AlertaVolatilidad(double umbralPorcentaje) {
        this.umbralPorcentaje = umbralPorcentaje;
    }

    public void alCambiarCotizacion(String simbolo, double precioActual, double variacionPorcentual) {
        double absVariacion = variacionPorcentual < 0 ? -variacionPorcentual : variacionPorcentual;
        if (absVariacion >= umbralPorcentaje) {
            System.out.println("[ALERTA VOLATILIDAD] " + simbolo + " varió " + variacionPorcentual + "% hasta $" + precioActual);
        }
    }
}