package com.project.inventory;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
// Indica que esta clase funciona como una suite de pruebas.
// Permite agrupar múltiples tests y ejecutarlos juntos.

@SelectPackages("com.project.inventory")
// Define el paquete donde JUnit debe buscar clases de test
// para incluirlas en esta suite.
// En este caso, todos los tests dentro del paquete com.project.inventory.

@IncludeTags("SmokeTestSuite")
// Filtra los tests seleccionados para ejecutar *solo* aquellos
// que estén marcados con el tag @Tag("SmokeTestSuite").
// Es decir, no se ejecutan todos los tests del paquete, solo los de fumado "rápido".

public class SmokeTestSuite {
    // La clase está vacía a propósito.
    // Su único propósito es agrupar tests según las anotaciones.
}
