package org.example.view;

import org.example.model.Producto; //Importación del modelo Producto

import java.util.List; // Importación necesaria para mostrar listas
import java.util.Scanner;

public class ProductoView {
    private Scanner scanner; // Se añadió un Scanner para leer la entrada del usuario

    public ProductoView() {
        this.scanner = new Scanner(System.in); // Inicializamos el Scanner
        System.out.println("Vista de Producto inicializada.");
    }

    // metodo para mostrar el menú principal
    public void mostrarMenuPrincipal() {
        System.out.println("\n--- Menú de Gestión de Productos ---");
        System.out.println("1. Listar Productos");
        System.out.println("2. Adicionar Producto");
        System.out.println("3. Descontar Stock de Producto");
        System.out.println("4. Salir");
        System.out.print("Ingrese su opción: ");
    }

    // metodo para obtener la opción del menú
    public int obtenerOpcionMenu() {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, ingrese un número.");
            scanner.next(); // Consumir la entrada inválida
            System.out.print("Ingrese su opción: ");
        }
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir la nueva línea restante
        return opcion;
    }

    // metodo para mostrar la lista de productos
    public void mostrarListaProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("\n--- No hay productos en el inventario. ---");
            return;
        }
        System.out.println("\n--- Lista de Productos ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("--------------------------");
    }

    // metodo para obtener los detalles de un nuevo producto
    public Producto obtenerDetallesNuevoProducto() {
        System.out.println("\n--- Adicionar Nuevo Producto ---");
        System.out.print("Nombre del Producto: ");
        String nombre = scanner.nextLine().trim();

        double precio = -1;
        while (precio < 0) {
            System.out.print("Precio: ");
            try {
                precio = Double.parseDouble(scanner.nextLine());
                if (precio < 0) {
                    System.out.println("El precio no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número para el precio.");
            }
        }

        int stock = -1;
        while (stock < 0) {
            System.out.print("Stock inicial: ");
            try {
                stock = Integer.parseInt(scanner.nextLine());
                if (stock < 0) {
                    System.out.println("El stock no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero para el stock.");
            }
        }

        if (nombre.isEmpty()) {
            System.out.println("El nombre del producto no puede estar vacío.");
            return null; // O lanzar una excepción
        }
        return new Producto(nombre, precio, stock);
    }
    //metodo para obtener el nombre del producto a descontar
    public String obtenerNombreProductoADescontar() {
        System.out.print("Ingrese el nombre del producto al que desea descontar stock: ");
        return scanner.nextLine().trim();
    }

    // metodo para obtener la cantidad a descontar
    public int obtenerCantidadADescontar() {
        int cantidad = -1;
        while (cantidad < 0) {
            System.out.print("Ingrese la cantidad a descontar: ");
            try {
                cantidad = Integer.parseInt(scanner.nextLine());
                if (cantidad < 0) {
                    System.out.println("La cantidad no puede ser negativa.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
        return cantidad;
    }

    // metodo para mostrar mensajes de exito o error
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

}