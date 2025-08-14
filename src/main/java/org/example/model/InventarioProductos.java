package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // Para manejar la posibilidad de que un producto no se encuentre

public class InventarioProductos {
    private List<Producto> productos;

    public InventarioProductos() {
        this.productos = new ArrayList<>();
        // Opcional: Añadir algunos productos iniciales para probar el menú
        adicionarProducto(new Producto("laptop", 1200.00, 10));
        adicionarProducto(new Producto("teclado", 85.50, 25));
        adicionarProducto(new Producto("mouse", 45.00, 50));
    }

    public void adicionarProducto(Producto nuevoProducto) {
        // Podrías añadir lógica aquí para no permitir productos con nombres duplicados
        productos.add(nuevoProducto);
    }

    public List<Producto> obtenerTodosLosProductos() {
        // Devolvemos una copia de la lista para evitar que se modifique directamente desde fuera
        return new ArrayList<>(productos);
    }

    public Optional<Producto> buscarProductoPorNombre(String nombre) {
        return productos.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .findFirst();
    }

    // Método para descontar stock, ahora a nivel de inventario
    public boolean descontarStockProducto(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProductoPorNombre(nombreProducto);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            if (producto.descontarStock(cantidad)) { // Llama al método de Producto
                // Mensaje de éxito o fracaso manejado por el controlador/vista
                return true;
            } else {
                System.out.println("No hay suficiente stock de '" + nombreProducto + "' para descontar " + cantidad + ". Stock actual: " + producto.getStock());
                return false;
            }
        } else {
            System.out.println("Producto '" + nombreProducto + "' no encontrado en el inventario.");
            return false;
        }
    }

    // **OPCIONAL:** Método para añadir stock a un producto existente (si se necesita en el futuro)
    public boolean adicionarStockProducto(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProductoPorNombre(nombreProducto);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            producto.adicionarStock(cantidad);
            System.out.println("Se añadieron " + cantidad + " unidades a '" + nombreProducto + "'. Nuevo stock: " + producto.getStock());
            return true;
        } else {
            System.out.println("Producto '" + nombreProducto + "' no encontrado en el inventario.");
            return false;
        }
    }
}
