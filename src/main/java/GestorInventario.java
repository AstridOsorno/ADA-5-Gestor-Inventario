import java.util.Locale;

public class GestorInventario {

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

    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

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
