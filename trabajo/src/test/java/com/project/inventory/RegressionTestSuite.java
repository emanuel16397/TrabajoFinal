package com.project.inventory;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
// Indica que esta clase define una suite de tests (un conjunto).
// Permite agrupar varios tests y ejecutarlos juntos.

@SelectPackages("com.project.inventory")
// Esta anotación indica en qué paquete buscar los tests que formarán parte de la suite.
// En este caso, todos los tests dentro del paquete "com.project.inventory".

@IncludeTags("regression")
// Filtra los tests para ejecutar **solo** los que tengan el tag "regression".
// Es decir, no todos los tests del paquete se ejecutan: solo aquellos marcados con @Tag("regression").

public class RegressionTestSuite {
    // Esta clase no necesita código dentro.
    // Su única función es agrupar y ejecutar los tests según las anotaciones.
}

