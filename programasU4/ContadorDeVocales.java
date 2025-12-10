

public class ContadorDeVocales{
    public static void main(String[] args) {
        
String[] palabras = new String[]{"universidad", "Ingenieria ", "Aprobar ", "escuela"};
      int contadorTotalVocales = 0;
      System.out.println("Contador total de Vocales ");
      String[] var3 = palabras;
      int var4 = palabras.length;

      for(int var5 = 0; var5 < var4; ++var5) {
         String palabra = var3[var5];
         String palabraMinuscula = palabra.toLowerCase();
         int i = 0;

         while(i < palabraMinuscula.length()) {
            char caracterActual = palabraMinuscula.charAt(i);
            switch (caracterActual) {
               case 'a':
               case 'e':
               case 'i':
               case 'o':
               case 'u':
                  ++contadorTotalVocales;
               default:
                  ++i;
            }
         }

         System.out.println("Palabra procesada: '" + palabra + "'");
      }

      System.out.println(" el numero de vocales son: " + contadorTotalVocales);













    }

}

      
   
   

  
   

