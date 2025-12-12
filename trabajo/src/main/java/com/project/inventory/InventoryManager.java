package com.project.inventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Clase encargada de gestionar el inventario de productos.
 * Permite agregar, eliminar, buscar y actualizar cantidades de productos.
 * Mantiene internamente una lista mutable, pero expone datos de forma segura
 * a través de listas inmodificables y uso de Optional.
 */
public class InventoryManager {

    /**
     * Lista interna donde se almacenan los productos del inventario.
     * Se declara final para garantizar que la referencia no cambie.
     */
    private final List<Product> products = new ArrayList<>();

    /**
     * Agrega un nuevo producto al inventario.
     *
     * @param p producto a agregar
     * @throws IllegalArgumentException si el producto es nulo o su ID ya existe
     */
    public void addProduct(Product p) {
        if (p == null)
            throw new IllegalArgumentException("El producto no puede ser nulo");

        // Evita duplicados por ID
        if (findById(p.getId()).isPresent())
            throw new IllegalArgumentException("Ya existe un producto con el mismo ID");

        products.add(p);
    }

    /**
     * Elimina un producto del inventario según su ID.
     *
     * @param id identificador del producto a eliminar
     * @throws IllegalArgumentException si el producto no existe
     */
    public void removeProduct(int id) {
        Product p = findById(id).orElseThrow(() ->
                new IllegalArgumentException("Producto no encontrado"));

        products.remove(p);
    }

    /**
     * Establece una nueva cantidad de stock para un producto específico.
     *
     * @param id           ID del producto
     * @param newQuantity  nueva cantidad absoluta
     * @throws IllegalArgumentException si el producto no existe o la cantidad es inválida
     */
    public void updateStock(int id, int newQuantity) {
        Product p = findById(id).orElseThrow(() ->
                new IllegalArgumentException("Producto no encontrado"));

        // Validación delegada al setter de Product
        p.setQuantity(newQuantity);
    }

    /**
     * Obtiene un producto por su ID.
     * Devuelve Optional para evitar null y obligar al manejo seguro del resultado.
     *
     * @param id ID a buscar
     * @return Optional con el producto si existe, vacío si no
     */
    public Optional<Product> getProduct(int id) {
        return findById(id);
    }

    /**
     * Devuelve una lista inmodificable de los productos actuales.
     * Esto evita que código externo altere la lista del inventario.
     *
     * @return lista no modificable de productos
     */
    public List<Product> listProducts() {
        return Collections.unmodifiableList(products);
    }

    /**
     * Cambia el stock sumando o restando unidades.
     * Utiliza el método updateStock() de Product para validaciones.
     *
     * @param id    ID del producto
     * @param delta cantidad a sumar (puede ser negativa)
     * @throws IllegalArgumentException si el producto no existe o el resultado sería negativo
     */
    public void changeStock(int id, int delta) {
        Product p = findById(id).orElseThrow(() ->
                new IllegalArgumentException("Producto no encontrado"));

        p.updateStock(delta);
    }

    /**
     * Busca internamente un producto por su ID.
     * Método privado utilizado por varias operaciones para evitar duplicar código.
     *
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    private Optional<Product> findById(int id) {
        return products.stream()
                .filter(pr -> pr.getId() == id)
                .findFirst();
    }
}

