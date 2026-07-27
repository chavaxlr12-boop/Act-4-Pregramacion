package com.inventario.model;

/**
 * Producto de tipo Alimento. Los alimentos básicos suelen estar exentos
 * de impuesto en muchas legislaciones; los no básicos (procesados)
 * pagan una tasa reducida. Ese matiz se resuelve dentro de la propia
 * clase, sin afectar a Producto ni a las demás subclases.
 */
public class Alimento extends Producto {

    private static final double TASA_REDUCIDA = 0.08;

    private final String fechaCaducidad;
    private final boolean esBasico;

    public Alimento(String codigo, String nombre, double precio, int cantidadEnStock,
                     String fechaCaducidad, boolean esBasico) {
        super(codigo, nombre, precio, cantidadEnStock);
        this.fechaCaducidad = fechaCaducidad;
        this.esBasico = esBasico;
    }

    @Override
    public double calcularImpuesto() {
        if (esBasico) {
            return 0.0;
        }
        return precio * cantidadEnStock * TASA_REDUCIDA;
    }

    @Override
    public String getCategoria() {
        return "Alimento";
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + String.format(" | Caduca: %s | Basico: %s", fechaCaducidad, esBasico ? "Si" : "No");
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public boolean isEsBasico() {
        return esBasico;
    }
}
