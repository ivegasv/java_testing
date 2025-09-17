package ejercicios;

import java.util.Scanner;

public class MayorDeDosNumeros {

    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);

        System.out.println("Verificar cual es el mayor de dos números:");
        System.out.println("Ingrese primer número");
        int numero1= scanner.nextInt();
        System.out.println("Ingrese segundo número");
        int numero2= scanner.nextInt();

        // Realizar la comparación

       if(numero1>numero2){
           System.out.println("El número " + numero1+ " es mayor que: "+numero2);

       }
       else
           if(numero2>numero1){
            System.out.println("El número " + numero2+ " es mayor que " +numero1);
           }
           else  System.out.println("El número " + numero1+ " es igual " + numero2);

    }
}
