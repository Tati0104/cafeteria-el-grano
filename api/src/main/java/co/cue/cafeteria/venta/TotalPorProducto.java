package co.cue.cafeteria.venta;

/** Una fila de GET /api/ventas/totales. En JPQL, sum() de enteros devuelve Long: por eso long. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
