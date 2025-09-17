package ejercicios;
/*
Todos los vendedores reciben un pago de S/1000 soles por semana
los vendedores que superen las 10 ventas obtienen un bono adicional de S/250
*/

import java.util.Scanner;

public class CalculadoraSalarioConBono {
    public static void main(String args []){

        //inicializar las variables con valores conocidos
        int salario=1000;
        int bono=250;
        int cuotaventas=10;

        //obtener el numero de ventas del empleado

        System.out.println("Cuántas ventas hizo el empleado esta semana");
        Scanner scanner= new Scanner(System.in);
        int ventas=scanner.nextInt();
        scanner.close();

        //comparar quienes superan las ventas
        if(ventas>cuotaventas)  {
          salario=salario +bono;

        }
        //resultado

            System.out.println("El pago del empleado es S/" + salario);



    }


}
