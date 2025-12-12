package com.project.inventory;

import java.util.Scanner;

/**
 * Clase principal del sistema de gestión de inventario.
 * Permite al usuario interactuar mediante un menú para agregar, eliminar,
 * actualizar, buscar y listar productos.
 */
public class Main {

    /** Scanner global utilizado para leer la entrada del usuario */
    private static final Scanner SC = new Scanner(System.in);

    /** Administrador de inventario que gestiona todas las operaciones sobre productos */
    private static final InventoryManager manager = new InventoryManager();

    /**
     * Método principal que inicia el programa.
     * Contiene el loop del menú interactivo y controla el flujo de la aplicación.
     */
    public static void main(String[] args) {
        seedSample(); // Carga productos iniciales de ejemplo
        boolean running = true;

        while (running) {
            printMenu(); // Muestra opciones disponibles al usuario
            try {
                int option = Integer.parseInt(SC.nextLine().trim());

                // Manejo de opciones mediante switch mejorado
                switch (option) {
                    case 1 -> addProduct();   // Agregar un nuevo producto
                    case 2 -> removeProduct(); // Eliminar producto existente
                    case 3 -> updateStock();   // Modificar cantidad de stock
                    case 4 -> listProducts();  // Mostrar todos los productos
                    case 5 -> searchProduct(); // Buscar producto por ID
                    case 0 -> {
                        System.out.println("Saliendo. ¡Adiós!");
                        running = false;       // Termina el programa
                    }
                    default -> System.out.println("Opción inválida. Intenta de nuevo.");
                }

            } catch (NumberFormatException e) {
                // Maneja errores cuando el usuario escribe texto en lugar de números
                System.out.println("Por favor ingresa una opción numérica.");
            } catch (Exception e) {
                // Captura cualquier error inesperado
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Imprime el menú principal con las opciones disponibles para el usuario.
     */
    private static void printMenu() {
        System.out.println("\n--- Inventory Manager ---");
        System.out.println("1. agregar producto");
        System.out.println("2. eliminar producto");
        System.out.println("3. actualizar stock (establecer cantidad)");
        System.out.println("4. listar productos");
        System.out.println("5. buscar producto por id");
        System.out.println("0. salir");
        System.out.print("Elige una opción: ");
    }

    /**
     * Solicita datos al usuario y agrega un nuevo producto al inventario.
     */
    private static void addProduct() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(SC.nextLine().trim());

            System.out.print("Nombre: ");
            String name = SC.nextLine().trim();

            System.out.print("Precio: ");
            double price = Double.parseDouble(SC.nextLine().trim());

            System.out.print("Cantidad: ");
            int qty = Integer.parseInt(SC.nextLine().trim());

            // Crea un nuevo producto con los datos ingresados
            Product p = new Product(id, name, price, qty);
            manager.addProduct(p);
            System.out.println("Producto agregado: " + p);

        } catch (NumberFormatException ex) {
            System.out.println("Entrada numérica inválida. Operación cancelada.");
        } catch (IllegalArgumentException ex) {
            // Excepciones de validación desde InventoryManager o Product
            System.out.println("Error: " + ex.getMessage());
        }
    }

    /**
     * Elimina un producto por su ID si existe en el inventario.
     */
    private static void removeProduct() {
        try {
            System.out.print("Producto ID: ");
            int id = Integer.parseInt(SC.nextLine().trim());

            manager.removeProduct(id);
            System.out.println("Producto eliminado.");

        } catch (NumberFormatException ex) {
            System.out.println("ID inválido.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    /**
     * Actualiza la cantidad en stock de un producto.
     */
    private static void updateStock() {
        try {
            System.out.print("Producto ID: ");
            int id = Integer.parseInt(SC.nextLine().trim());

            System.out.print("Nueva cantidad: ");
            int qty = Integer.parseInt(SC.nextLine().trim());

            manager.updateStock(id, qty);
            System.out.println("Cantidad actualizada.");

        } catch (NumberFormatException ex) {
            System.out.println("Entrada numérica inválida.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    /**
     * Lista todos los productos almacenados en el inventario.
     */
    private static void listProducts() {
        System.out.println("\nProductos actuales:");
        manager.listProducts().forEach(System.out::println);
    }

    /**
     * Busca un producto por su ID e imprime su información.
     */
    private static void searchProduct() {
        try {
            System.out.print("Producto ID: ");
            int id = Integer.parseInt(SC.nextLine().trim());

            // Utiliza Optional para mostrar resultado si existe
            manager.getProduct(id).ifPresentOrElse(
                    p -> System.out.println(p),
                    () -> System.out.println("Producto no encontrado")
            );
        } catch (NumberFormatException ex) {
            System.out.println("ID inválido.");
        }
    }

    /**
     * Carga datos iniciales de ejemplo para pruebas.
     * Estos productos solo sirven para mostrar el funcionamiento del sistema.
     */
    private static void seedSample() {
        try {
            manager.addProduct(new Product(1, "Camara", 1500, 100));
            manager.addProduct(new Product(2, "Notebook", 2750, 50));
            manager.addProduct(new Product(3, "Celular", 800, 200));
        } catch (Exception ignored) {
            // Se ignoran errores porque los datos son solo de ejemplo
        }
    }
}
