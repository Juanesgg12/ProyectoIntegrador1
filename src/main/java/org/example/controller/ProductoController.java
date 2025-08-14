package org.example.controller;

// Importamos las clases del modelo y la vista
import org.example.model.InventarioProductos; // importación para el Inventario
import org.example.model.Producto;
import org.example.view.ProductoView;

import java.util.List; // Importación necesaria para manejar listas de productos

public class ProductoController {
    //El controlador ahora tiene una referencia a un InventarioProductos
    private InventarioProductos inventario;
    private ProductoView view; // El controlador tiene una referencia a la vista

    // Constructor del controlador ahora recibe el InventarioProductos
    public ProductoController(InventarioProductos inventario, ProductoView view) {
        this.inventario = inventario;
        this.view = view;
        System.out.println("Controlador de Productos inicializado con inventario.");
    }

    // metodo para ejecutar el menú principal
    public void ejecutarMenu() {
        int opcion;
        do {
            view.mostrarMenuPrincipal(); // Mostrar el menú
            opcion = view.obtenerOpcionMenu(); // Obtener la opción del usuario

            switch (opcion) {
                case 1:
                    listarProductos();
                    break;
                case 2:
                    adicionarProducto();
                    break;
                case 3:
                    descontarProducto(); // **MODIFICACIÓN:** Renombrado para mayor claridad
                    break;
                case 4:
                    view.mostrarMensaje("Saliendo de la aplicación. ¡Hasta luego!");
                    break;
                default:
                    view.mostrarMensaje("Opción inválida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);
    }

    //metodo para listar todos los productos
    public void listarProductos() {
        List<Producto> productos = inventario.obtenerTodosLosProductos();
        view.mostrarListaProductos(productos);
    }

    // metodo para adicionar un nuevo producto
    public void adicionarProducto() {
        Producto nuevoProducto = view.obtenerDetallesNuevoProducto();
        if (nuevoProducto != null) {
            inventario.adicionarProducto(nuevoProducto);
            view.mostrarMensaje("Producto '" + nuevoProducto.getNombre() + "' añadido exitosamente.");
        } else {
            view.mostrarMensaje("No se pudo añadir el producto. Detalles inválidos.");
        }
    }

    //metodo para descontar stock de un producto por nombre
    public void descontarProducto() {
        String nombreProducto = view.obtenerNombreProductoADescontar();
        int cantidadADescontar = view.obtenerCantidadADescontar();

        if (nombreProducto != null && !nombreProducto.trim().isEmpty() && cantidadADescontar > 0) {
            if (inventario.descontarStockProducto(nombreProducto, cantidadADescontar)) {
                view.mostrarMensaje("Se descontaron " + cantidadADescontar + " unidades de '" + nombreProducto + "'.");
            } else {
                // El mensaje de error ya se maneja en InventarioProductos
            }
        } else {
            view.mostrarMensaje("Entrada inválida. Asegúrese de proporcionar un nombre y una cantidad válida.");
        }
    }


}