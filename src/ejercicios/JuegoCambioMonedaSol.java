package ejercicios;

import java.util.Scanner;

public class JuegoCambioMonedaSol {

    public static void main(String[] args) {

        double unCentimo=0.01;
        double cincoCentimos=0.05;
        double diezcentimos=0.10;
        double venticincocentimos= 0.25;

        int sol=1;

        Scanner scanner= new Scanner(System.in);
        System.out.println("BIENVENIDO A NUESTRO JUEGO DE MONEDAS: CAMBIO POR UN SOL"+
                "SU META ES INGRESAR SUFICIENTE CAMBIO PARA SER EXACTAMENTE S/1.00");

        System.out.println("Ingresar sus monedas de un céntimo: S/0.01");
        int numeroMonedasUnCentimo= scanner.nextInt();
        System.out.println("Ingresar sus monedas de cinco céntimo: S/0.05");
        int numeroMonedasCincoCentimo= scanner.nextInt();
        System.out.println("Ingresar sus monedas de diez céntimo: S/0.10");
        int numeroMonedasDiezCentimo= scanner.nextInt();
        System.out.println("Ingresar sus monedas de veintecinco céntimos: S/0.25");
        int numeroMonedasVeintiCincoCentimo= scanner.nextInt();
        scanner.close();

        double total =numeroMonedasUnCentimo*unCentimo+numeroMonedasCincoCentimo*cincoCentimos+
                numeroMonedasDiezCentimo*diezcentimos+numeroMonedasVeintiCincoCentimo*venticincocentimos;

        if(total<1){

            double montoFaltante= sol-total;
            System.out.println("Lo siento perdiste. Te falta para llegar al s/1.00:"+ String.format("%.2f",montoFaltante) + " céntimos");
        }
        else
            if(total>1){
                double montoExcendete= total-sol;
                System.out.println("Lo siento perdiste. Te excediste al S/1.00 en:"+ String.format("%.2f",montoExcendete)+" Céntimos");

            }
            else {

                System.out.println("Ganaste el juego. Tus monedas llegaron al "+ total);
            }

    }

}
