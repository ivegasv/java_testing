package ejercicios;

import java.util.Scanner;

public class NumeroPositivoNegativo {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Verifica si es un número positivo o negativo:");
        System.out.println("Ingresa un número:");
        int numero = scanner.nextInt();
        if( numero==0){
            System.out.println("El numero "+ numero+ " no es positivo ni negativo");

        }
        else
            if (numero>0){

            System.out.println("El número " + numero +" es positivo");
        }
        else System.out.println("El número "+ numero + "  es negativo");
    }
}
