/**
 * Reúne las reglas básicas del inventario.
 * @author Axel Morales
 * @version 1.0
 */
public class GestorInventario {
    /** Crea un gestor de inventario. */
    public GestorInventario() { }

    /**
     * Calcula el precio con descuento y un 5 % extra para clientes frecuentes.
     * @param precioBase precio inicial, no negativo
     * @param porcentajeDescuento descuento entre 0 y 100
     * @param esClienteFrecuente indica si aplica el descuento extra
     * @return precio final
     * @throws IllegalArgumentException si el precio o descuento es inválido
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (!Double.isFinite(porcentajeDescuento) || porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;
        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }
    /**
     * Comprueba si el stock cubre la cantidad solicitada, incluso si es exacta.
     * @param stockActual unidades disponibles
     * @param cantidadSolicitada unidades solicitadas
     * @return true si hay suficiente stock y los datos son válidos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }
    /**
     * Genera un código con la categoría en mayúsculas y el número de lote.
     * @param categoria nombre de la categoría
     * @param numero número positivo de lote
     * @return código del lote, o null si la categoría está vacía o es nula
     * @throws IllegalArgumentException si la categoría es válida y el número no es positivo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser positivo");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
