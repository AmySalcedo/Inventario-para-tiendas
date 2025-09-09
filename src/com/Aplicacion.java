package com;

import com.clases.*;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();


        Televisor tv1 = new Televisor("Samsung Smart TV", 1500.0, 5, 55, "4K");
        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Laptop Lenovo", 1200.0, 3, "Lenovo", 16, "LN12345");
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("MacBook Pro", 2500.0, 2, "Apple", 32, "MBP56789");


        tienda.agregarProducto(tv1);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);

        tienda.mostrarProductos();

        tienda.realizarVenta("Samsung Smart TV");
        tienda.realizarVenta("Laptop Lenovo");
        tienda.realizarVenta("Laptop Lenovo");
        tienda.realizarVenta("Laptop Lenovo"); // Debería agotarse aquí
        tienda.realizarVenta("Laptop Lenovo"); // Mostrar "Producto agotado"


        System.out.println("\n=== Inventario Actualizado ===");
        tienda.mostrarProductos();
    }
}
