package org.example;

import dao.ProductoDAO;
import modelo.Producto;

public class Main {
    static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("--- INICIANDO SISTEMA ---");

        // 1. Creamos el producto usando el constructor seguro que hicimos
        // Fíjate que no le paso ID, solo Nombre, Código y Precio.
        Producto nuevoProducto = new Producto("Papas Margarita", "770112233", 2500);

        // 2. Lo guardamos en la base de datos
        dao.guardarProducto(nuevoProducto);

        // 3. Imprimimos el inventario para confirmar que Postgres le asignó un ID
        System.out.println("\n--- INVENTARIO ACTUALIZADO ---");
        for (Producto p : dao.listarProductos()) {
            System.out.println(STR."ID: \{p.getIdProducto()} | Nombre: \{p.getNombre()} | Precio: $\{p.getPrecioVenta()}");
        }

        int idABuscar = 1; // Cambia este número por uno que exista en tu DBeaver
        System.out.println("Buscando producto con ID: " + idABuscar + "...");

        Producto encontrado = dao.buscarPorId(idABuscar);

        if (encontrado != null) {
            System.out.println("¡Producto encontrado!");
            System.out.println("Nombre: " + encontrado.getNombre());
            System.out.println("Precio: $" + encontrado.getPrecioVenta());
        } else {
            System.out.println("Lo sentimos, no existe un producto con el ID " + idABuscar);
        }
    }
}