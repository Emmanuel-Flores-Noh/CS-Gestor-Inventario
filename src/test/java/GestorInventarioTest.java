import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GestorInventarioTest {
    @Test
    @DisplayName("Aplica el descuento y el 5% adicional a un cliente frecuente")
    void calcularPrecioFinal_conDescuentoYClienteFrecuente() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 10.0;
        boolean esClienteFrecuente = true;
        double precioEsperado = 85.5; // 100 - 10% = 90; 90 - 5% = 85.5

        // Act (Actuar)
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente);

        // Assert (Afirmar)
        assertEquals(precioEsperado, resultado, 0.0001);
    }

    @Test
    @DisplayName("Aplica solo el descuento a un cliente no frecuente")
    void calcularPrecioFinal_conDescuentoSinClienteFrecuente() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = 200.0;
        double porcentajeDescuento = 25.0;
        boolean esClienteFrecuente = false;
        double precioEsperado = 150.0; // 200 - 25% = 150

        // Act (Actuar)
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente);

        // Assert (Afirmar)
        assertEquals(precioEsperado, resultado, 0.0001);
    }

    @Test
    @DisplayName("Con descuento del 0% el precio final es igual al precio base")
    void calcularPrecioFinal_conDescuentoCero() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = 80.0;
        double porcentajeDescuento = 0.0;
        boolean esClienteFrecuente = false;

        // Act (Actuar)
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente);

        // Assert (Afirmar)
        assertEquals(precioBase, resultado, 0.0001);
    }

    @Test
    @DisplayName("Lanza una excepción si el precio base es negativo")
    void calcularPrecioFinal_conPrecioNegativo() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = -50.0;
        double porcentajeDescuento = 10.0;
        boolean esClienteFrecuente = false;

        // Act (Actuar)
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente));

        // Assert (Afirmar)
        assertEquals("El precio no puede ser negativo", excepcion.getMessage());
    }

    @Test
    @DisplayName("Lanza una excepción si el descuento es negativo")
    void calcularPrecioFinal_conDescuentoNegativo() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = -10.0; // aumentaría el precio a 110
        boolean esClienteFrecuente = false;

        // Act y Assert (Actuar y Afirmar)
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente));
    }

    @Test
    @DisplayName("Lanza una excepción si el descuento es mayor a 100%")
    void calcularPrecioFinal_conDescuentoMayorACien() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        double precioBase = 100.0;
        double porcentajeDescuento = 150.0; // daría un precio final de -50
        boolean esClienteFrecuente = false;

        // Act + Assert (Actuar y Afirmar)
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, esClienteFrecuente));
    }

    @Test
    @DisplayName("Hay stock suficiente cuando el stock supera la cantidad solicitada")
    void hayStockSuficiente_conStockMayor() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 10;
        int cantidadSolicitada = 4;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Hay stock suficiente cuando el stock es exactamente igual a la cantidad solicitada")
    void hayStockSuficiente_conStockExacto() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 5;
        int cantidadSolicitada = 5;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertTrue(resultado);
    }

    @Test
    @DisplayName("No hay stock suficiente cuando el stock es menor a la cantidad solicitada")
    void hayStockSuficiente_conStockMenor() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 3;
        int cantidadSolicitada = 4;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertFalse(resultado);
    }

    @Test
    @DisplayName("No hay stock suficiente si la cantidad solicitada es 0")
    void hayStockSuficiente_conCantidadCero() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 10;
        int cantidadSolicitada = 0;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertFalse(resultado);
    }

    @Test
    @DisplayName("No hay stock suficiente si la cantidad solicitada es negativa")
    void hayStockSuficiente_conCantidadNegativa() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 10;
        int cantidadSolicitada = -3;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertFalse(resultado);
    }

    @Test
    @DisplayName("No hay stock suficiente si el stock actual es negativo")
    void hayStockSuficiente_conStockNegativo() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = -1;
        int cantidadSolicitada = 1;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertFalse(resultado);
    }

    @Test
    @DisplayName("No hay stock suficiente si el stock actual es 0")
    void hayStockSuficiente_conStockCero() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        int stockActual = 0;
        int cantidadSolicitada = 1;

        // Act (Actuar)
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert (Afirmar)
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Genera el código de lote en mayúsculas y sin espacios")
    void generarCodigoLote_conCategoria_Normalizado() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        String categoria = "  electronica ";
        int numero = 42;
        String codigoEsperado = "ELECTRONICA-42";

        // Act (Actuar)
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert (Afirmar)
        assertEquals(codigoEsperado, resultado);
    }

    @Test
    @DisplayName("Devuelve null si la categoría es nula")
    void generarCodigoLote_conCategoriaNula() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        String categoria = null;
        int numero = 1;

        // Act (Actuar)
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert (Afirmar)
        assertNull(resultado);
    }

    @Test
    @DisplayName("Devuelve null si el número de lote es negativo")
    void generarCodigoLote_conNumeroNegativo() {
        // Arrange (Preparar)
        GestorInventario gestor = new GestorInventario();
        String categoria = "ropa";
        int numero = -5; // actualmente genera "ROPA--5"

        // Act (Actuar)
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert (Afirmar)
        assertNull(resultado);
    }
}
