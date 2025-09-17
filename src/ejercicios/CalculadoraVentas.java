package ejercicios;
/*
IF ELSE
* Se espera que los vendedores realicen al menos 10 ventas por semana
*Para aquellos que lo hacen, reciben un mensaje de felicitacion.
*para aquellos que no lo hacen, se les informa cuántas ventas les faltaron.
 */


import java.util.Scanner;

public class CalculadoraVentas {
    public static void main(String []args){

       //inicializar los valores

       int cuantasVenta=10;

       //obtener los valores

        System.out.print("Ingresar el numero de ventas que realizó en esta semana:");
        Scanner scanner= new Scanner(System.in);
        int ventas= scanner.nextInt();
        scanner.close();


        // realizar la comparacion

        if(ventas>=cuantasVenta){
            System.out.println("!Felicitaciones! usted llego a la meta de ventas.");

        }
        // para aquellos que no cumplen, se les informa cuantas ventas le faltan
        else {
 int ventafaltantes=cuantasVenta - ventas;

            System.out.println("Lo sentimos  no llego a la meta.Te faltaron"+ ventafaltantes + " ventas");
        }

    }

}
