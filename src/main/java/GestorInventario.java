/**
 * Reglas de negocio de un inventario: precio final, disponibilidad de stock y
 * códigos de lote.
 *
 * @author Emmanuel Adrian Flores Noh
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calcula el precio final aplicando el descuento y, para clientes
     * frecuentes, un 5% adicional sobre el total ya descontado (así los
     * descuentos nunca superan el 100%).
     *
     * @param precioBase          precio antes de descuentos. No puede ser negativo
     * @param porcentajeDescuento descuento de 0 a 100. Fuera de ese rango subiría el precio o lo volvería negativo
     * @param esClienteFrecuente  {@code true} para aplicar el 5% adicional
     * @return el precio final, entre 0 y {@code precioBase}
     * @throws IllegalArgumentException si el precio es negativo o el descuento está fuera de 0 a 100, para no cobrar un precio incorrecto
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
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
     * Indica si el stock alcanza para surtir la cantidad solicitada. Si son
     * iguales, sí alcanza: el pedido se surte aunque el inventario quede en 0.
     *
     * @param stockActual        unidades disponibles, si es negativo, el inventario es inconsistente
     * @param cantidadSolicitada unidades pedidas, debe ser mayor a 0
     * @return {@code true} si el stock es mayor o igual a lo solicitado.
     *         {@code false} si no alcanza o algún valor es inválido
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código de un lote con formato {@code CATEGORIA-NUMERO}. La
     * categoría se pasa a mayúsculas y sin espacios en los extremos, para que
     * {@code " ropa "} y {@code "Ropa"} den el mismo código.
     *
     * @param categoria categoría del producto. No puede ser nula ni estar en blanco
     * @param numero    número del lote. Debe ser mayor a 0 para evitar códigos como {@code ROPA--5}
     * @return el código del lote, por ejemplo {@code ROPA-7}, o {@code null} si algún dato es inválido
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
