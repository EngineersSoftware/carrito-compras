import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.devsenior.andresh.Carrito;
import com.devsenior.andresh.Producto;
import com.devsenior.andresh.ProductoInvalidoException;

class CarritoTest {

    @Test
    @DisplayName("Deberia calcular el total correctamente con objetos de Producto")
    void testCalcularTotalConProductos() throws ProductoInvalidoException {
        // Implementar el test
        // Arrange
        Carrito carrito = new Carrito();
        Producto lapiz = new Producto("Lápiz", 1.50);
        Producto cuaderno = new Producto("Cuaderno", 3.00);

        // ACT
        carrito.agregarProducto(lapiz, 2);
        carrito.agregarProducto(cuaderno, 1);

        // Assert
        assertEquals(6.00, carrito.calcularTotal(), "El total deberia ser 8.00");
        assertEquals(3, carrito.totalProductos(), "Deberia haber un 3 productos en el carrito");
    }

    @Test
    @DisplayName("Deberia lanzar una excepcion si el producto es nullo")
    void testProductoNulo(){
        Carrito carrito = new Carrito();

        assertThrows(ProductoInvalidoException.class, () -> {
            carrito.agregarProducto(null, 1);
        });
    }
}
