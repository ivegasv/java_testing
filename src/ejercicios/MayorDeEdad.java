package ejercicios;

import java.util.Scanner;

public class MayorDeEdad {
    public static void main(String[] args) {
        //Declara variable estática
        int mayorEdad = 18;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Verifica si una persona es mayor de edad:");
        System.out.println("Ingrese edad de la persona:");
        int edad = scanner.nextInt();
        scanner.close();
        if(edad>=mayorEdad){

            System.out.println("Eres mayor de edad");
        }
        else System.out.println("Eres menor de edad");



    }

}

