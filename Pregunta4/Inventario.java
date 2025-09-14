// Pregunta 4: Inventario con sobrecarga - versión simple con control de error
import java.util.ArrayList;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    // Sobrecarga 1: solo nombre
    public Producto(String n) {
        this(n, 0, 1);
    }

    // Sobrecarga 2: nombre y precio
    public Producto(String n, double p) {
        this(n, p, 1);
    }

    // Sobrecarga 3: nombre, precio y cantidad
    public Producto(String n, double p, int c) {
        if (p < 0 || c < 0) {
            throw new IllegalArgumentException("Precio o cantidad no válidos");
        }
        nombre = n;
        precio = p;
        cantidad = c;
    }

    @Override
    public String toString() {
        return nombre + " - " + precio + " - " + cantidad;
    }
}

public class Inventario {
    ArrayList<Producto> lista = new ArrayList<>();

    // Método para agregar productos
    public void agregar(Producto p) {
        lista.add(p);
    }

    // Mostrar inventario
    public void mostrar() {
        System.out.println("\nInventario actual:");
        for (Producto p : lista) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Inventario inv = new Inventario();

        // Agregar productos válidos
        inv.agregar(new Producto("Lapicero"));
        inv.agregar(new Producto("Cuaderno", 3.5));
        inv.agregar(new Producto("Mochila", 50, 2));
        inv.agregar(new Producto("Laptop", 100.0, 15)); // Nuevo producto válido

        // Intentar agregar un producto inválido (precio negativo)
        try {
            inv.agregar(new Producto("Parlantes", -80, 2)); // Ejemplo con error
        } catch (IllegalArgumentException e) {
            System.out.println("Error al agregar producto: " + e.getMessage());
        }

        // Mostrar inventario final
        inv.mostrar();
    }
}