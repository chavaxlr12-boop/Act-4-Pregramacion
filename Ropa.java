package com.inventario.model;

/**
 * Producto de tipo Ropa. Hereda de Producto y agrega talla, color
 * y temporada. Aplica IVA general, igual que Electronico, pero se
 * mantiene como una clase separada porque su información propia
 * (talla, color, temporada) es distinta y podría evolucionar
 * de forma independiente (por ejemplo, tallas por región).
 */
public class Ropa extends Producto {

    private static final double TASA_IVA = 0.16;

    private final String talla;
    private final String color;
    private final String temporada;

    public Ropa(String codigo, String nombre, double precio, int cantidadEnStock,
                String talla, String color, String temporada) {
        super(codigo, nombre, precio, cantidadEnStock);
        this.talla = talla;
        this.color = color;
        this.temporada = temporada;
    }

    @Override
    public double calcularImpuesto() {
        return precio * cantidadEnStock * TASA_IVA;
    }

    @Override
    public String getCategoria() {
        return "Ropa";
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + String.format(" | Talla: %s | Color: %s | Temporada: %s", talla, color, temporada);
    }

    public String getTalla() {
        return talla;
    }

    public String getColor() {
        return color;
    }

    public String getTemporada() {
        return temporada;
    }
}
