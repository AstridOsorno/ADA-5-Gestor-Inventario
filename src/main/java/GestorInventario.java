import java.util.Locale;

/**
 * Aplica las reglas de precios, disponibilidad de existencias y códigos de lote
 * del inventario.
 *
 * Estas operaciones permiten consultar si un pedido puede atenderse y calcular
 * sus datos comerciales.
 *
 * @author AstridOsorno
 * @version 1.0-SNAPSHOT
 */
public class GestorInventario {

    /**
     * Calcula el precio después del descuento comercial y del beneficio por
     * frecuencia del cliente.
     *
     * El descuento comercial admite desde el 0% hasta el 100%, ambos incluidos,
     * para evitar recargos o importes negativos por porcentajes fuera del rango.
     * A los clientes frecuentes se les aplica un 5% adicional sobre el subtotal
     * ya descontado; los porcentajes no se suman. Por ejemplo, un precio de 100
     * con un descuento del 20% queda en 76 para un cliente frecuente.
     *
     * @param precioBase precio original, finito y mayor o igual a cero
     * @param porcentajeDescuento porcentaje comercial finito entre 0 y 100,
     *                            ambos incluidos
     * @param esClienteFrecuente {@code true} para aplicar el beneficio adicional
     *                          del 5% sobre el subtotal
     * @return precio tras aplicar los descuentos, sin redondeo monetario
     * @throws IllegalArgumentException si el precio es negativo o no finito,
     *                                  o si el descuento no es finito o está
     *                                  fuera del rango permitido
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (!Double.isFinite(precioBase) || precioBase < 0) {
            throw new IllegalArgumentException("El precio debe ser finito y no negativo");
        }
        if (!Double.isFinite(porcentajeDescuento)
                || porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe ser finito y estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Comprueba si las existencias alcanzan para atender una solicitud positiva.
     *
     * El stock exacto permite atender el pedido completo. Los valores negativos
     * de stock y las cantidades solicitadas menores o iguales a cero se consideran
     * solicitudes que no pueden atenderse y producen {@code false}.
     * Esta consulta no descuenta ni reserva unidades.
     *
     * @param stockActual número de unidades disponibles
     * @param cantidadSolicitada número de unidades que se desea obtener
     * @return {@code true} si la solicitud es positiva y el stock es mayor o igual
     *         a esa cantidad; {@code false} si no alcanza o las entradas son inválidas
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código de lote a partir de una categoría y un número positivo.
     *
     * @param categoria categoría del producto; puede ser nula o estar en blanco
     * @param numero número de lote, que debe ser mayor que cero si la categoría
     *               es válida
     * @return código con el formato {@code CATEGORIA-numero}, o {@code null}
     *         cuando la categoría es nula o está en blanco
     * @throws IllegalArgumentException si la categoría es válida y el número
     *                                  de lote es menor o igual a cero
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser mayor que cero");
        }
        return categoria.trim().toUpperCase(Locale.ROOT) + "-" + numero;
    }
}
