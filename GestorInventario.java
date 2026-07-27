package com.inventario;

import com.inventario.model.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la colección de productos del inventario. Trabaja siempre
 * contra el tipo Producto (la clase abstracta), nunca contra las
 * subclases concretas: por eso puede agregar y listar Electronico,
 * Alimento o Ropa exactamente de la misma forma (polimorfismo).
 */
public class GestorInventario {

    private final List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void listarInventario() {
        for (Producto producto : productos) {
            // obtenerDetalles() y calcularImpuesto() ejecutan la versión
            // sobreescrita según el tipo REAL del objeto en tiempo de
            // ejecución, no según el tipo declarado (Producto).
            System.out.println(producto.obtenerDetalles());
        }
    }

    public double calcularValorTotalInventario() {
        double total = 0.0;
        for (Producto producto : productos) {
            total += producto.calcularValorInventario();
        }
        return total;
    }

    public double calcularImpuestoTotal() {
        double total = 0.0;
        for (Producto producto : productos) {
            total += producto.calcularImpuesto();
        }
        return total;
    }

    public int contarProductos() {
        return productos.size();
    }
}
