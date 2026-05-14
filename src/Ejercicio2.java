import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        // Creamos un objeto Scanner para leer los datos que ingrese el usuario
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Programa para multiplicar 3 números ---");

        // Solicitamos los tres números
        System.out.print("Ingresa el primer número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double num2 = scanner.nextDouble();

        System.out.print("Ingresa el tercer número: ");
        double num3 = scanner.nextDouble();

        // Calculamos la multiplicación
        double resultado = num1 * num2 * num3;

        // Mostramos el resultado de la operación
        System.out.println("\nEl resultado de la multiplicación es: " + resultado);

        // Evaluamos si es mayor, menor o igual a 100
        if (resultado >= 100) {
            System.out.println("El número es mayor o igual a 100");
        } else if (resultado < 100) {
            System.out.println("Número menor a 100");
        }

        // Cerramos el scanner para liberar recursos
        scanner.close();
    }
}
