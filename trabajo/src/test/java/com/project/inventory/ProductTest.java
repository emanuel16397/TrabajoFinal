package com.project.inventory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;


@Tag("SmokeTestSuite") 
// Esta etiqueta permite ejecutar estos tests como parte del conjunto "SmokeTestSuite".
// Los smoke tests se usan para verificar que lo básico del sistema funciona.

public class ProductTest {

    @ParameterizedTest 
    // Indica que este test se ejecutará varias veces con diferentes valores.
    @CsvSource({
            "1, Pen, 1.5, 10",
            "2, Paper, 0.2, 100",
            "3, Glue, 2.0, 0"
    })
    @DisplayName("Crear producto válido") 
    // Descripción visible cuando se corre el test.
    void createProductValid(int id, String name, double price, int qty) {

        // Act: crear el producto usando los datos del CSV
        Product p = new Product(id, name, price, qty);

        // Assert: verificar que los valores fueron asignados correctamente
        assertEquals(id, p.getId());                     // El ID debe coincidir
        assertEquals(name.trim(), p.getName());          // El nombre se compara sin espacios extra
        assertEquals(price, p.getPrice());               // El precio debe ser el mismo
        assertEquals(qty, p.getQuantity());              // La cantidad debe ser igual a la proporcionada
    }

    @ParameterizedTest
    @CsvSource({
            "0, Name, 1.0, 1",    // ID = 0 → inválido
            "-1, Name, 1.0, 1"    // ID = negativo → inválido
    })
    @DisplayName("ID inválido lanza excepción")
    void invalidIdThrows(int id, String name, double price, int qty) {

        // Act + Assert:
        // Se espera que el constructor lance IllegalArgumentException
        assertThrows(
                IllegalArgumentException.class,
                () -> new Product(id, name, price, qty) // Crear producto con ID inválido
        );
    }
}


