// Pregunta 3: Colecciones con ArrayList - 
import java.util.ArrayList;

public class ListaEstudiantes {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();

        // agregar
        nombres.add("Juan");
        nombres.add("Diego");
        nombres.add("Alex");
        nombres.add("Joe");
        nombres.add("Miluska");

        System.out.println("Lista completa: " + nombres);

        // eliminar el tercero (índice 2)
        nombres.remove(2);

        System.out.println("Lista actualizada: " + nombres);
    }
}