package ejercicios;

import java.util.Scanner;

public class ResultadoGrado {
    /*
    *If- ELSE-IF
    * Mostrar el grado de un estudiante en función a su puntaje en la prueba
    * Si el grado es menor a 60, mostramos la letra E
    * Si el grado es menor a 70, mostramos la letra D
    * SI el grado es menor a 80, mostramos la letra C
    * Si el grado es menor a 90, mostramos la letra B
    * Si no se cumple ninguna condición, mostramos la letra A
     */


    // declaramos variables


    public static void main (String args[]){

        System.out.println("Ingresar el puntaje de la prueba");
        Scanner scanner= new Scanner(System.in);
        double puntaje =scanner.nextDouble();
        scanner.close();

        // Determinar el grado
         char grado;
         if (puntaje<60){

             grado='E';

         }
         else if (puntaje<70){
             grado='D';

         } else if (puntaje<80) {
             grado='C';

         }
         else if (puntaje<90){
             grado='B';
         }
         else grado='A';

         System.out.println("Su grado es:" +grado);

    }
}
