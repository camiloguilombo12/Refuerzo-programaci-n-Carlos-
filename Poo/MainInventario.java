package Poo;

import java.util.ArrayList;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

class Inventario {
    ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            if (p.nombre.equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public double valorTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.precio * p.cantidad;
        }
        return total;
    }
}

public class MainInventario {
    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        inventario.agregarProducto(new Producto("Manzanas", 1200, 10));
        inventario.agregarProducto(new Producto("Leche", 3500, 5));
        inventario.agregarProducto(new Producto("Arroz", 2500, 3));

        Producto buscado = inventario.buscarProducto("Arroz");

        if (buscado != null) {
            System.out.println("Producto elegido: " + buscado.nombre +" tiene un Precio de: " + buscado.precio + " y la Cantidad llevada es de: " + buscado.cantidad);
        } else {
            System.out.println("Producto no encontrado.");
        }

        System.out.println("Valor total del inventario: " + inventario.valorTotal());
    }
}
