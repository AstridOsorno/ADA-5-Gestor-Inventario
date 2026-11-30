import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de regresion de las reglas de GestorInventario.
 * Cada prueba usa una instancia nueva, datos fijos y aserciones automaticas,
 * sin archivos, red ni dependencias entre pruebas.
 */
public class GestorInventarioTest {

    private static final double TOLERANCIA = 0.000001;

    @Test
    void calcularPrecioFinalAplicaElCincoPorCientoAdicionalAlClienteFrecuente() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 20.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, true);

        // Assert
        assertEquals(76.0, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinalConDescuentoCeroConservaElPrecio() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 0.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false);

        // Assert
        assertEquals(100.0, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinalConDescuentoTotalDevuelveCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false);

        // Assert
        assertEquals(0.0, resultado, TOLERANCIA);
    }

    @Test
    void calcularPrecioFinalRechazaElDescuentoNegativo() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = -10.0;

        // Act
        Executable calcularPrecio = () -> gestor.calcularPrecioFinal(
                precioBase, porcentajeDescuento, false);

        // Assert
        assertThrows(IllegalArgumentException.class, calcularPrecio);
    }

    @Test
    void calcularPrecioFinalRechazaElDescuentoMayorACien() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 110.0;

        // Act
        Executable calcularPrecio = () -> gestor.calcularPrecioFinal(
                precioBase, porcentajeDescuento, false);

        // Assert
        assertThrows(IllegalArgumentException.class, calcularPrecio);
    }

    @Test
    void hayStockSuficienteDevuelveFalseCuandoElStockEsMenor() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        int stockActual = 4;
        int cantidadSolicitada = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficienteDevuelveTrueCuandoElStockEsExacto() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        int stockActual = 5;
        int cantidadSolicitada = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void generarCodigoLoteRecortaLaCategoriaYLaConvierteAMayusculas() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        String categoria = " ropa ";
        int numero = 7;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("ROPA-7", resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaNulaDevuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        String categoria = null;
        int numero = 1;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteConCategoriaVaciaDevuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        String categoria = "";
        int numero = 1;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteRechazaNumeroCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        String categoria = "HOGAR";
        int numero = 0;

        // Act
        Executable generarCodigo = () -> gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertThrows(IllegalArgumentException.class, generarCodigo);
    }

    @Test
    void generarCodigoLoteRechazaNumeroNegativo() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        String categoria = "HOGAR";
        int numero = -1;

        // Act
        Executable generarCodigo = () -> gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertThrows(IllegalArgumentException.class, generarCodigo);
    }
}
