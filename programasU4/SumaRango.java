import java.util.Scanner;

public class SumaRango {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar los números al usuario
        System.out.print("Introduce el inicio del rango (A): ");
        int A = sc.nextInt();

        System.out.print("Introduce el fin del rango (B): ");
        int B = sc.nextInt();

        // Verificar que A <= B
        if (A > B) {
            
            System.out.println("Error: El inicio del rango (A) debe ser menor o igual que el fin (B).");
        } else {
            int suma = 0;

            // Calcular la suma usando un ciclo for
            for (int i = A; i <= B; i++) {
                suma += i;
            }

            // Mostrar el resultado
            System.out.println("La suma de los números entre " + A + " y " + B + " es: " + suma);
        }

        sc.close();
    }
}