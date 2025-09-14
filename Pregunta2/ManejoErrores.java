import java.util.Scanner;

public class ManejoErrores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese dividendo: ");
            int a = sc.nextInt();

            System.out.print("Ingrese divisor: ");
            int b = sc.nextInt();

            int r = a / b;
            System.out.println("Resultado: " + r);
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre cero.");
        }

        sc.close();
    }
}