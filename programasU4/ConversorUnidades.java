import java.util.Scanner;

public class ConversorUnidades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar el valor numérico al usuario
        System.out.print("Introduce el valor a convertir: ");
        double valor = sc.nextDouble();

        // Mostrar el menú de opciones
        System.out.println("\nElige una opción de conversión:");
        System.out.println("1. Kilómetros a Millas");
        System.out.println("2. Centígrados a Fahrenheit");
        System.out.println("3. Metros a Pies");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        // Variable para guardar el resultado
        double resultado;

        // Estructura switch para seleccionar la conversión
        switch (opcion) {
            case 1:
                resultado = valor * 0.621371;
                System.out.println(valor + " kilómetros equivalen a " + resultado + " millas.");
                break;
            case 2:
                resultado = valor * 9 / 5 + 32;
                System.out.println(valor + " °C equivalen a " + resultado + " °F.");
                break;
            case 3:
                resultado = valor * 3.28084;
                System.out.println(valor + " metros equivalen a " + resultado + " pies.");
                break;
            default:
                System.out.println("Opción no válida. Debes elegir 1, 2 o 3.");
        }

        sc.close();
    }
}