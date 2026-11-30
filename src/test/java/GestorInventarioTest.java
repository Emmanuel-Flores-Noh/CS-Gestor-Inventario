import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
}
