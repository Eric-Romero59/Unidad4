
import java.util.Scanner;

public class CalculadoraArea {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double area = 0.0;
      double PI = Math.PI;
      System.out.println("elgie la figura que desee calcular ");
      System.out.println("1) Círculo");
      System.out.println("2) Rectángulo");
      int opcion = scanner.nextInt();
      switch (opcion) {
         case 1:
            System.out.print("Introduce el radio: ");
            double radio = scanner.nextDouble();
            area = Math.PI * radio * radio;
            System.out.printf("Área del Círculo: ", area);
            break;
         case 2:
            System.out.print("Introduce la base: ");
            double base = scanner.nextDouble();
            System.out.print("Introduce la altura: ");
            double altura = scanner.nextDouble();
            area = base * altura;
            System.out.printf("Área del Rectángulo:" + area, area);
      }

      if (area >= 0.0) {
         System.out.println("Comparación");
         if (area > 100.0) {
            System.out.printf("El área (%.2f) es MAYOR que 100 u².", area);
         } else if (area < 100.0) {
            System.out.printf("El área (%.2f) es MENOR que 100 u².", area);
         }
      }

      scanner.close();
   }
}
