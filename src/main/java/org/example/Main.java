package org.example;

import dao.ProductoDAO;
import modelo.Producto;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        // Herramienta para leer el teclado
        Scanner teclado = new Scanner(System.in);
        ProductoDAO productoDao = new ProductoDAO();

        // Variable que mantendrá vivo el programa
        boolean salir = false;

        System.out.println("¡Bienvenido al sistema del Minimarket!");

        // El bucle que repite el menú hasta que salir sea 'true'
        while (!salir) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Ver todos los productos");
            System.out.println("2. Buscar producto por ID");
            System.out.println("3. Registrar nuevo producto");
            System.out.println("4. Registrar una venta (Básico)");
            System.out.println("5. Salir");
            System.out.println("======================");
            System.out.print("Elige una opción: ");

            // Leemos lo que escribe el usuario
            int opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiamos el "Enter" fantasma (¡Muy importante!)

            // Evaluamos la opción elegida
            switch (opcion) {
                case 1:
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    for (Producto p : productoDao.listarProductos()) {
                        System.out.println("ID: " + p.getIdProducto() + " | " + p.getNombre() + " | Precio: $" + p.getPrecioVenta());
                    }
                    break;

                case 2:
                    System.out.println("\n--- BUSCAR PRODUCTO ---");
                    System.out.print("Escribe el ID del producto: ");
                    int idBuscar = teclado.nextInt();
                    teclado.nextLine(); // Limpiamos el buffer

                    Producto pEncontrado = productoDao.buscarPorId(idBuscar);
                    if (pEncontrado != null) {
                        System.out.println("Encontrado: " + pEncontrado.getNombre() + " a $" + pEncontrado.getPrecioVenta());
                    } else {
                        System.out.println("No se encontró ningún producto con ese ID.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- REGISTRAR PRODUCTO ---");
                    System.out.print("Nombre del producto: ");
                    String nombre = teclado.nextLine(); // Aquí leemos texto, por eso usamos nextLine

                    System.out.print("Código de barras: ");
                    String codigo = teclado.nextLine();

                    System.out.print("Precio de venta: ");
                    int precio = teclado.nextInt();
                    teclado.nextLine(); // Limpiamos el buffer

                    Producto nuevoProd = new Producto(nombre, codigo, precio);
                    productoDao.guardarProducto(nuevoProd);
                    // El DAO ya se encarga de imprimir "Producto registrado exitosamente"
                    break;

                case 4:
                    System.out.println("\n--- REGISTRO DE VENTA ---");
                    System.out.println("Módulo en construcción. ¡Pronto conectaremos aquí tu VentaDAO!");
                    break;

                case 5:
                    System.out.println("\nCerrando el sistema... ¡Hasta pronto!");
                    salir = true; // Esto rompe el bucle while
                    break;

                default:
                    System.out.println("\nOpción no válida. Por favor, elige un número del 1 al 5.");
                    break;
            }
        }

        // Cerramos el teclado para liberar recursos de la computadora
        teclado.close();
    }
}