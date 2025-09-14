// Pregunta 5: Múltiples excepciones - versión personalizada
import java.util.Scanner;

// Excepción personalizada
class NumeroNegativoException extends Exception {
    public NumeroNegativoException(String msg) {
        super(msg);
    }
}

public class ManejoExcepciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese un número entero positivo: ");
            String entrada = sc.nextLine();

            int numero = Integer.parseInt(entrada);

            if (numero < 0) {
                throw new NumeroNegativoException("❌ No se permiten números negativos.");
            }

            System.out.println("✅ Número ingresado correctamente: " + numero);

        } catch (NumberFormatException e) {
            System.out.println("⚠️ Error: Debe ingresar un número válido (ejemplo: 15).");
        } catch (NumeroNegativoException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Ocurrió un error inesperado: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Programa terminado.");
        }
    }
}
