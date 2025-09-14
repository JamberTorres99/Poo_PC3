// Pregunta 1: Sobrecarga de Métodos
// Clase Calculadora con métodos sumar sobrecargados

class Calculadora {

    // Método que suma 2 enteros
    public int sumar(int a, int b) {
        return a + b;
    }

    // Método que suma 3 enteros
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Método que suma 2 decimales
    public double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Suma de 2 enteros: " + calc.sumar(4, 10));
        System.out.println("Suma de 3 enteros: " + calc.sumar(3, 7, 2));
        System.out.println("Suma de 2 decimales: " + calc.sumar(4.5, 2.3));
    }
}