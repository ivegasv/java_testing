package ejercicios;

import java.util.Scanner;

public class SumaEnteros {

    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);

        System.out.println("Ingreso un número:");
        int numero1=scanner.nextInt();
        System.out.println("Ingreso otro número:");
        int numero2= scanner.nextInt();
        scanner.close();

        // calcular suma

        int suma= numero1+numero2;

        //Mostrar resultado

        System.out.println("La suma es:"+ suma);

    }

}
