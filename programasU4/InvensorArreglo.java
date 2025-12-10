
import java.util.Scanner;
public class InvensorArreglo{
    public static void main(String[] args) {
    


    Scanner sc=new
    Scanner(System.in );
    int[] numeros=new int[5];
    System.out.println("Inversor de Arreglo Numerico ");
    
    for(int i =0; i< numeros.length;i++){

        System.out.println("Ingrese el numero"+ (i+1)+":");
        numeros[i]=sc.nextInt();
    }
System.out.println("NUmeros en orden inverso ");
for(int i =numeros.length-1;i>=0;i--){

    System.out.println(numeros[i]+ "");
}

System.out.println();
sc.close();
    }


}