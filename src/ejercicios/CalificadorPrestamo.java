package ejercicios;

import java.util.Scanner;

public class CalificadorPrestamo {





    public static void main(String args[]){
        int tiempoRequerido=2;
        int valor= 3000;
        Scanner scanner =new Scanner(System.in);
        System.out.println("Ingrese el salario del trabajor");
         double salario = scanner.nextDouble();

        System.out.println("Ingrese el tiempo del trabajor");
        int tiempoTrabajador = scanner.nextInt();
        scanner.close();

        if((salario >= valor) && (tiempoTrabajador>=tiempoRequerido)){
            System.out.println("Accedes al prestamo");

        }
        else{
            System.out.println("No cumples la condiciones");
        }

    }

}
