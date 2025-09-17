package ejercicios;

import java.util.Scanner;

public class DivisionMostrandoCocienteResiduo {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Ingrese número 1:");
        int numero1= scanner.nextInt();
        System.out.println("Ingrese número 2:");
        int numero2= scanner.nextInt();

        // calcular el cociente y residuo

        int cociente= numero1 / numero2;

        int residuo= numero1-(numero2*cociente);

        System.out.println("El cociente es:" + cociente);
        System.out.println("El residuo es:" + residuo);
    }
}
