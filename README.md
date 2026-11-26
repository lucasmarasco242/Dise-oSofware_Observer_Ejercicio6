Ejercicio 6 - Panel de Cotizaciones Bursátiles en Tiempo Real

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para notificar actualizaciones de precio y variación porcentual de una acción a distintos paneles de visualización y alertas.
El programa cuenta con:
- Una interfaz ObservadorCotizacion con el método alCambiarCotizacion(String simbolo, double precioActual, double variacionPorcentual).
- Tres clases observadoras (PanelGrafico, PanelResumen y AlertaVolatilidad) que muestran los datos o disparan alerta según su regla.
- Una clase CotizacionAccion que calcula la variación porcentual al actualizar el precio y notifica a los suscriptores usando una copia sincronizada de la lista.

Luego, dentro del método main, se crea una acción, se suscriben los paneles y se realizan dos actualizaciones de precio.

Lógica utilizada

La lógica del programa consiste en:
- Calcular la variación porcentual respecto al precio anterior cada vez que se actualiza la cotización.
- Enviar datos primitivos y texto en la notificación para evitar sobrecarga de objetos innecesarios.
- Copiar la lista de observadores dentro de un bloque sincronizado antes de notificar para evitar fallos ante cambios concurrentes en los suscriptores.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[GRAFICO] AAPL -> Precio: $102.0 (2.0%)
[RESUMEN] AAPL | Actual: $102.0 | Variación: 2.0%
[GRAFICO] AAPL -> Precio: $108.5 (6.372549019607843%)
[RESUMEN] AAPL | Actual: $108.5 | Variación: 6.372549019607843%
[ALERTA VOLATILIDAD] AAPL varió 6.372549019607843% hasta $108.5

Captura de pantalla

<img width="670" height="285" alt="image" src="https://github.com/user-attachments/assets/3e1c10dc-a182-4781-a3b7-e5eb9670bfb6" />
