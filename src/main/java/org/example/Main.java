package org.example;

import dao.ProductoDAO;
import modelo.Producto;

public class Main {
     static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("--- LISTA ANTES DE ELIMINAR ---");
        for (modelo.Producto p : dao.listarProductos()) {
            System.out.println("ID: " + p.getIdProducto() + " | Nombre: " + p.getNombre());
        }

        // Cambia el número 1 por el ID del producto que quieres destruir
        int idABorrar = 1;
        System.out.println("\nIntentando eliminar el ID: " + idABorrar + "...");

        // Llamamos al método destructor
        dao.eliminarProducto(idABorrar);

        System.out.println("\n--- LISTA DESPUÉS DE ELIMINAR ---");
        for (modelo.Producto p : dao.listarProductos()) {
            System.out.println("ID: " + p.getIdProducto() + " | Nombre: " + p.getNombre());
        }
    }
}