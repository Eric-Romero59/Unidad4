import java.util.Scanner;

public class GeneradorDeSecuencia {
   public GeneradorDeSecuencia() {
   }

   public static void generarSecuencia(int N) {
      String[] paridad = new String[]{"Par", "Impar"};
      System.out.println("Secuencia de 1 hasta " + N);

      for(int i = 1; i <= N; ++i) {
         System.out.println(paridad[i % 2]);
      }

      System.out.println("--");
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.println("Generador de Secuencia ");
      System.out.print("Ingrese un número entero positivo : ");
      if (scanner.hasNextInt()) {
         int numeroN = scanner.nextInt();
         if (numeroN > 0) {
            generarSecuencia(numeroN);
         } else {
            System.out.println("Error: Debe ingresar un número entero positivo.");
         }
      } else {
         System.out.println("Error: Entrada inválida. Debe ingresar un número entero.");
      }

      scanner.close();
   }
}
