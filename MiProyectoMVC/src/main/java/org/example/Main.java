package org.example;

// Importamos las clases necesarias de nuestros paquetes MVC
import org.example.controller.ProductoController;
import org.example.model.InventarioProductos; // Nueva importación para InventarioProductos
// Eliminada: import org.example.model.Producto; (ya no se usa directamente aquí)
import org.example.view.ProductoView;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando la aplicación MVC de gestión de inventario...");

        //  Crear el Modelo principal (Inventario de Productos)
        System.out.println("\n--- Creando el Inventario de Productos (Modelo) ---");
        InventarioProductos inventario = new InventarioProductos();

        // 2. Crear la Vista (instanciar la clase ProductoView)
        System.out.println("\n--- Creando la Vista ---");
        ProductoView view = new ProductoView();

        //  3. Crear el Controlador y conectarlo al Inventario y la Vista
        System.out.println("\n--- Creando el Controlador y conectando Modelo-Vista ---");
        ProductoController controller = new ProductoController(inventario, view);

        // Iniciar el menú principal a través del controlador
        controller.ejecutarMenu();

    }
}