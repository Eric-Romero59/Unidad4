
import java.util.Scanner;

public class CalculadoraDePromedio {
   public CalculadoraDePromedio() {
   }

   public static double calcularPromedio(int[] calificaciones, int tamano) {
      double suma = 0.0;

      for(int i = 0; i < tamano; ++i) {
         suma += (double)calificaciones[i];
      }

      return tamano > 0 ? suma / (double)tamano : 0.0;
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
      int[] calificaciones = new int[5];
      System.out.println(" Calculadora de Promedio de 5 Calificaciones ");

      for(int i = 0; i < 5; ++i) {
         System.out.print("Ingrese la calificación entera #" + (i + 1) + ": ");
         calificaciones[i] = scanner.nextInt();
      }

      double promedioFinal = calcularPromedio(calificaciones, 5);
      System.out.printf("El promedio de las %d calificaciones es: %.2f%n", 5, promedioFinal);
      scanner.close();
   }
}
