package com.project.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("regression") // Indica que estos tests pertenecen al grupo "regression" para ejecutar por categoría.
public class InventoryManagerTest {

    private InventoryManager manager; // Instancia del sistema a probar.

    @BeforeEach
    void setup() {
        // Este método se ejecuta ANTES de cada test.
        // Se usa para crear un InventoryManager nuevo y evitar que los tests se afecten entre sí.
        manager = new InventoryManager();
    }

    @Test
    @DisplayName("Add and listar productos") // Nombre descriptivo del test
    void addAndList() {
        // Arrange: crear un producto
        Product p = new Product(1, "A", 1.0, 10);

        // Act: agregarlo al inventario
        manager.addProduct(p);

        // Act: obtener la lista de productos
        List<Product> list = manager.listProducts();

        // Assert: validar que la lista tenga un elemento y que sea el esperado
        assertEquals(1, list.size());      // Debe haber un producto
        assertEquals(p, list.get(0));      // Y debe ser el mismo objeto agregado
    }

    @Test
    @DisplayName("Eliminar producto")
    void removeProduct() {
        // Arrange: crear y agregar producto
        Product p = new Product(1, "A", 1.0, 10);
        manager.addProduct(p);

        // Act: eliminar ese producto por id
        manager.removeProduct(1);

        // Assert: la lista debe quedar vacía
        assertTrue(manager.listProducts().isEmpty());
    }

    @Test
    @DisplayName("Cambiar stock con delta")
    void changeStock() {
        // Arrange: producto con stock inicial 10
        Product p = new Product(1, "A", 1.0, 10);
        manager.addProduct(p);

        // Act: modificar stock restando 5 unidades
        manager.changeStock(1, -5);

        // Assert: el nuevo stock debe ser 5
        assertEquals(5, manager.getProduct(1).get().getQuantity());
    }

    @Test
    @DisplayName("No se puede agregar producto con id duplicado")
    void duplicateId() {
        // Arrange: dos productos con el mismo id
        Product p1 = new Product(1, "A", 1.0, 10);
        Product p2 = new Product(1, "B", 2.0, 5);

        manager.addProduct(p1);

        // Assert: agregar un segundo producto con el mismo id debe lanzar excepción
        assertThrows(IllegalArgumentException.class,
                () -> manager.addProduct(p2));
    }
}
