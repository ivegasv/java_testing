package ejercicios;

import java.util.Scanner;

public class NumeroIguales {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Verifica si dos numero son iguales");
        System.out.println("Ingresa primer número:");
        int numero1= scanner.nextInt();
        System.out.println("Ingresa segundo número:");
        int numero2=scanner.nextInt();
        scanner.close();

        // Realizar la comparación
        if(numero1==numero2){

            System.out.println("Ambos números son iguales");
        }
        else System.out.println("Ambos números son diferentes");
    }
}
