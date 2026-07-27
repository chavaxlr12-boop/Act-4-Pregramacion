package com.inventario;

import com.inventario.model.Alimento;
import com.inventario.model.Electronico;
import com.inventario.model.Producto;
import com.inventario.model.Ropa;

/**
 * Programa principal: demuestra el uso del polimorfismo.
 *
 * Se instancian objetos de distintas subclases (Electronico, Alimento,
 * Ropa) pero todos se manejan a través de la referencia común Producto.
 * Al llamar a obtenerDetalles() o calcularImpuesto() sobre cada uno,
 * Java ejecuta en tiempo de ejecución la implementación específica de
 * la subclase real del objeto, no la de Producto.
 */
public class Main {

    public static void main(String[] args) {
        GestorInventario gestor = new GestorInventario();

        gestor.agregarProducto(new Electronico("ELE-001", "Laptop 14 pulgadas", 899.99, 12, 12, "110-220V"));
        gestor.agregarProducto(new Electronico("ELE-002", "Audifonos Bluetooth", 45.50, 40, 6, "5V"));
        gestor.agregarProducto(new Alimento("ALI-001", "Arroz 1kg", 22.00, 200, "2026-12-01", true));
        gestor.agregarProducto(new Alimento("ALI-002", "Chocolate en barra", 18.75, 150, "2027-01-15", false));
        gestor.agregarProducto(new Ropa("ROP-001", "Playera de algodon", 149.00, 80, "M", "Azul", "Verano"));
        gestor.agregarProducto(new Ropa("ROP-002", "Chamarra impermeable", 599.00, 25, "L", "Negro", "Invierno"));

        System.out.println("=== Inventario completo (polimorfismo en accion) ===");
        gestor.listarInventario();

        System.out.println();
        System.out.println("Total de productos registrados : " + gestor.contarProductos());
        System.out.printf("Valor total del inventario      : $%.2f%n", gestor.calcularValorTotalInventario());
        System.out.printf("Impuesto total del inventario    : $%.2f%n", gestor.calcularImpuestoTotal());

        demostrarPolimorfismoIndividual();
    }

    /**
     * Prueba adicional y explicita de polimorfismo: una misma variable
     * de tipo Producto apunta a objetos de distintas subclases, y la
     * llamada a los mismos metodos produce resultados distintos segun
     * el tipo real del objeto.
     */
    private static void demostrarPolimorfismoIndividual() {
        System.out.println();
        System.out.println("=== Prueba de polimorfismo: mismo metodo, distinto comportamiento ===");

        Producto[] muestra = {
            new Electronico("ELE-TEST", "Tablet", 300.0, 5, 12, "5V"),
            new Alimento("ALI-TEST", "Leche", 25.0, 60, "2026-08-10", true),
            new Ropa("ROP-TEST", "Gorra", 99.0, 30, "U", "Rojo", "Todo el ano")
        };

        for (Producto producto : muestra) {
            System.out.println(producto.getCategoria() + " -> " + producto.obtenerDetalles());
        }
    }
}
