package com.inventario.model;

/**
 * Producto de tipo Electrónico. Hereda atributos y comportamiento
 * común de Producto y añade sus propios atributos (garantía, voltaje).
 *
 * Aplica IVA general (16%) y, además de los detalles base, agrega
 * información propia mediante sobreescritura de obtenerDetalles().
 */
public class Electronico extends Producto {

    private static final double TASA_IVA = 0.16;

    private final int garantiaMeses;
    private final String voltaje;

    public Electronico(String codigo, String nombre, double precio, int cantidadEnStock,
                        int garantiaMeses, String voltaje) {
        super(codigo, nombre, precio, cantidadEnStock);
        this.garantiaMeses = garantiaMeses;
        this.voltaje = voltaje;
    }

    @Override
    public double calcularImpuesto() {
        return precio * cantidadEnStock * TASA_IVA;
    }

    @Override
    public String getCategoria() {
        return "Electronico";
    }

    @Override
    public String obtenerDetalles() {
        // Reutiliza el formato base (herencia) y le añade el dato propio
        // de esta subclase, demostrando extensión del comportamiento.
        return super.obtenerDetalles() + String.format(" | Garantia: %d meses | Voltaje: %s", garantiaMeses, voltaje);
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public String getVoltaje() {
        return voltaje;
    }
}
