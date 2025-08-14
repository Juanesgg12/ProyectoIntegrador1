package org.example.model;

// Removida la importación no utilizada
// import org.w3c.dom.ls.LSOutput;

//encapsulación solo se puede modificar adentro de la clase
public class Producto {
    private String nombre;
    private double precio;
    private int stock;

   //constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;

    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Mantienes tu método existente para descontar stock

    public boolean descontarStock(int cantidad) {
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
            return true;
        } else {
            return false;
        }
    }

    // adicionar stock

    public void adicionarStock(int cantidad) {
        this.stock += cantidad;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio: $" +  precio + ", Stock: " + stock;
    }
}
