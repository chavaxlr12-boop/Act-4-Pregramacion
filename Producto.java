package com.inventario.model;

/**
 * Clase abstracta que representa un producto genérico dentro del
 * inventario. Concentra los atributos y el comportamiento COMÚN a
 * todos los productos (herencia), y obliga a cada subclase concreta
 * (Electronico, Alimento, Ropa, ...) a definir su propia forma de
 * calcular el impuesto y su categoría (polimorfismo).
 *
 * No se puede instanciar directamente ("new Producto(...)" no compila):
 * solo tiene sentido a través de una subclase concreta.
 */
public abstract class Producto implements Inventariable {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidadEnStock;

    protected Producto(String codigo, String nombre, double precio, int cantidadEnStock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadEnStock = cantidadEnStock;
    }

    // ---- Métodos abstractos: cada subclase DEBE implementarlos ----

    /**
     * Cada categoría de producto tributa distinto (electrónicos e IVA
     * general, alimentos exentos o con tasa reducida, etc.), por lo que
     * el cálculo se delega a la subclase concreta.
     */
    public abstract double calcularImpuesto();

    /**
     * Nombre legible de la categoría del producto (p. ej. "Electrónico").
     */
    public abstract String getCategoria();

    // ---- Métodos concretos: comportamiento compartido por herencia ----

    @Override
    public double calcularValorInventario() {
        return precio * cantidadEnStock;
    }

    @Override
    public String obtenerDetalles() {
        return String.format(
            "[%s] %-22s | Categoria: %-12s | Precio: $%8.2f | Stock: %4d | Impuesto: $%7.2f | Valor total: $%10.2f",
            codigo, nombre, getCategoria(), precio, cantidadEnStock, calcularImpuesto(), calcularValorInventario()
        );
    }

    // ---- Getters / Setters ----

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadEnStock() {
        return cantidadEnStock;
    }

    public void setCantidadEnStock(int cantidadEnStock) {
        this.cantidadEnStock = cantidadEnStock;
    }
}
