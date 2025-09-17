package ejercicios;

import java.util.Scanner;

public class RestaCualquierNumero {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Resta dos números:");

        System.out.println("Ingrese número 1:");
        float numero1= scanner.nextFloat();
        System.out.println("Ingrese número 2:");
        float numero2= scanner.nextFloat();

        //Calcular resta

        float resta= numero1-numero2;

        // Mostrar resultado

        System.out.println("La resta es:"+resta);

    }
}
