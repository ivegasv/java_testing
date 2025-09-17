package ejercicios;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);
        System.out.println("Ingrese el número a calcular el factorial:");
        int numero= scanner.nextInt();
        // inicializar variables

        int i=1;
        int factorial=1;

        while (i<= numero){
            factorial = factorial*i;
            i=1+i;

        }

        System.out.println("El factorial del número " + numero + " es:" + factorial);


    }
}
