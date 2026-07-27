package com.inventario.model;

/**
 * Interfaz que define el contrato que debe cumplir cualquier objeto
 * que pueda participar en el sistema de inventario, sin importar
 * si es un Producto o cualquier otro tipo de entidad futura.
 *
 * Al programar contra esta interfaz (y no contra clases concretas),
 * el resto del sistema puede tratar cualquier implementación de forma
 * uniforme: esto es polimorfismo por interfaz.
 */
public interface Inventariable {

    /**
     * Calcula el valor monetario total que ese elemento representa
     * dentro del inventario (por ejemplo, precio * cantidad en stock).
     */
    double calcularValorInventario();

    /**
     * Devuelve una representación textual con los detalles relevantes
     * del elemento. Cada tipo concreto decide qué información mostrar.
     */
    String obtenerDetalles();
}
