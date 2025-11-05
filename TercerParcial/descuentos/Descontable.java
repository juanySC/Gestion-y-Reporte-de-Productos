package descuentos;


public interface Descontable {
    /**
     * Aplica un descuento sobre el precio base del producto.
     * @param porcentaje porcentaje de descuento (interpretado en %)
     * @return nuevo precioBase después de aplicar el descuento
     * @throws IllegalArgumentException si el porcentaje no es aceptado por la implementación
     */
    double aplicarDescuento(double porcentaje);
}
