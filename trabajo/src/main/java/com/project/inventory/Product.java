package com.project.inventory;

import java.util.Objects;

/**
 * Representa un producto dentro del inventario.
 * Contiene información básica como id, nombre, precio y cantidad.
 * Realiza validaciones para asegurar datos consistentes.
 */
public class Product {

    /** Identificador único del producto */
    private int id;

    /** Nombre del producto */
    private String name;

    /** Precio unitario del producto */
    private double price;

    /** Cantidad disponible en inventario */
    private int quantity;

    /**
     * Constructor que crea un producto aplicando validaciones en todos los atributos.
     *
     * @param id        identificador único del producto
     * @param name      nombre del producto
     * @param price     precio del producto
     * @param quantity  cantidad inicial disponible
     */
    public Product(int id, String name, double price, int quantity) {
        setId(id);           // Validación incluida en setter
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    /** @return ID del producto */
    public int getId() {
        return id;
    }

    /**
     * Asigna un ID positivo al producto.
     *
     * @param id nuevo identificador
     * @throws IllegalArgumentException si el ID es cero o negativo
     */
    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("La identificación debe ser positiva");
        this.id = id;
    }

    /** @return nombre del producto */
    public String getName() {
        return name;
    }

    /**
     * Asigna un nombre no vacío al producto.
     *
     * @param name nuevo nombre
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacío");

        this.name = name.trim(); // Se elimina posible espacio extra
    }

    /** @return precio del producto */
    public double getPrice() {
        return price;
    }

    /**
     * Establece el precio del producto.
     *
     * @param price nuevo precio
     * @throws IllegalArgumentException si el precio es negativo
     */
    public void setPrice(double price) {
        if (price < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo");
        this.price = price;
    }

    /** @return cantidad disponible */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Define la cantidad disponible de stock.
     *
     * @param quantity nueva cantidad
     * @throws IllegalArgumentException si la cantidad es negativa
     */
    public void setQuantity(int quantity) {
        if (quantity < 0)
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        this.quantity = quantity;
    }

    /**
     * Modifica el stock sumando o restando unidades.
     *
     * @param change cantidad a modificar (positiva o negativa)
     * @throws IllegalArgumentException si el resultado final sería negativo
     */
    public void updateStock(int change) {
        int newQ = this.quantity + change;
        if (newQ < 0)
            throw new IllegalArgumentException("La cantidad resultante no puede ser negativa");
        this.quantity = newQ;
    }

    /**
     * Representación amigable del producto para mostrar en pantalla.
     */
    @Override
    public String toString() {
        return String.format(
                "Producto{id=%d, nombre='%s', precio=%.2f, cantidad=%d}",
                id, name, price, quantity
        );
    }

    /**
     * Dos productos se consideran iguales si comparten el mismo ID.
     * Esto es útil cuando se almacenan en colecciones como HashSet o listas.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Mismo objeto en memoria
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return id == product.id;    // Compara únicamente por ID
    }

    /**
     * Genera código hash consistente con equals(), basado en el ID.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
