public class CotizacionAccion {
    private String simbolo;
    private double precioAnterior;
    private double precioActual;
    private ObservadorCotizacion[] observadores = new ObservadorCotizacion[10];
    private int cantidad = 0;

    public CotizacionAccion(String simbolo, double precioInicial) {
        this.simbolo = simbolo;
        this.precioAnterior = precioInicial;
        this.precioActual = precioInicial;
    }

    public synchronized void suscribir(ObservadorCotizacion observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public synchronized void desuscribir(ObservadorCotizacion observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void actualizarPrecio(double nuevoPrecio) {
        double variacion = 0.0;
        if (precioActual != 0.0) {
            variacion = ((nuevoPrecio - precioActual) / precioActual) * 100.0;
        }
        this.precioAnterior = this.precioActual;
        this.precioActual = nuevoPrecio;
        notificar(variacion);
    }

    private void notificar(double variacion) {
        ObservadorCotizacion[] copia;
        int total;
        synchronized (this) {
            copia = new ObservadorCotizacion[cantidad];
            for (int i = 0; i < cantidad; i++) {
                copia[i] = observadores[i];
            }
            total = cantidad;
        }
        for (int i = 0; i < total; i++) {
            copia[i].alCambiarCotizacion(simbolo, precioActual, variacion);
        }
    }
}