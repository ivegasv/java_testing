package ejercicios;

import java.util.Scanner;

public class MulticaDosNumerosCualquiera {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Multiplica dos números:");
        System.out.println("Ingrese número 1:");
        float numero1= scanner.nextFloat();
        System.out.println("Ingrese número 2:");
        float numero2= scanner.nextFloat();

        // calcular multiplicación

        float multiplacion = numero1*numero2;


        //Mostrar resultado

        System.out.println("La multiplicación es :"+multiplacion);
    }

}
