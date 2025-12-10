import java.util.Scanner;

public class ClasificadorCalificaciones {

    // Función que clasifica la calificación
    public static String clasificarCalificacion(int calificacion) {
        if (calificacion >= 90 && calificacion <= 100) {
            return "Sobresaliente";
        } else if (calificacion >= 80 && calificacion <= 89) {
            return "Notable";
        } else if (calificacion >= 70 && calificacion <= 79) {
            return "Aprobatorio";
        } else if (calificacion >= 0 && calificacion <= 69) {
            return "Reprobatorio";
        } else {
            return "Calificación fuera de rango (0-100)";
        }
    }//

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce una calificación (0-100): ");
        int calificacion = entrada.nextInt();

        // Llamada a la función
        String resultado = clasificarCalificacion(calificacion);

        System.out.println("Resultado: " + resultado);

        entrada.close();
    }
}