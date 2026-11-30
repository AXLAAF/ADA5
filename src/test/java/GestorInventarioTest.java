import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {
    @Test void precioSinDescuento() {
        GestorInventario gestor = new GestorInventario();
        double resultado = gestor.calcularPrecioFinal(100, 0, false);
        assertEquals(100, resultado, 0.001);
    }
    @Test void descuentoTotal() {
        GestorInventario gestor = new GestorInventario();
        double resultado = gestor.calcularPrecioFinal(100, 100, false);
        assertEquals(0, resultado, 0.001);
    }
    @Test void descuentoClienteFrecuente() {
        GestorInventario gestor = new GestorInventario();
        double resultado = gestor.calcularPrecioFinal(100, 20, true);
        assertEquals(76, resultado, 0.001);
    }
    @Test void descuentoNegativo() {
        GestorInventario gestor = new GestorInventario();
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(100, -1, false));
    }
    @Test void descuentoMayorACien() {
        GestorInventario gestor = new GestorInventario();
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(100, 101, false));
    }
    @Test void precioNegativo() {
        GestorInventario gestor = new GestorInventario();
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(-1, 0, false));
    }
    @Test void stockExacto() {
        GestorInventario gestor = new GestorInventario();
        boolean resultado = gestor.hayStockSuficiente(5, 5);
        assertTrue(resultado);
    }
    @Test void stockInsuficiente() {
        GestorInventario gestor = new GestorInventario();
        boolean resultado = gestor.hayStockSuficiente(4, 5);
        assertFalse(resultado);
    }
    @Test void solicitudInvalida() {
        GestorInventario gestor = new GestorInventario();
        boolean resultado = gestor.hayStockSuficiente(5, 0);
        assertFalse(resultado);
    }
    @Test void codigoNormal() {
        GestorInventario gestor = new GestorInventario();
        String resultado = gestor.generarCodigoLote(" alimentos ", 4);
        assertEquals("ALIMENTOS-4", resultado);
    }
    @Test void categoriaNula() {
        GestorInventario gestor = new GestorInventario();
        String resultado = gestor.generarCodigoLote(null, 1);
        assertNull(resultado);
    }
    @Test void categoriaVacia() {
        GestorInventario gestor = new GestorInventario();
        String resultado = gestor.generarCodigoLote("  ", 1);
        assertNull(resultado);
    }
    @Test void loteCero() {
        GestorInventario gestor = new GestorInventario();
        assertThrows(IllegalArgumentException.class, () -> gestor.generarCodigoLote("ropa", 0));
    }
    @Test void loteNegativo() {
        GestorInventario gestor = new GestorInventario();
        assertThrows(IllegalArgumentException.class, () -> gestor.generarCodigoLote("ropa", -1));
    }
}
