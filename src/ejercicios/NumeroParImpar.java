package ejercicios;

import com.sun.source.doctree.EscapeTree;

import java.util.Scanner;

public class NumeroParImpar {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Verifica si es un número par o impar:");
         System.out.println("Ingrese un número:");
         int numero= scanner.nextInt();
         scanner.close();
         int parimpar= numero%2;
         if(numero==0){
             System.out.println("El número "+ numero+ " no es par ni impar");
         }
         else
             if(parimpar>=1){

             System.out.println("El numero " +numero+ " es impar");
         }
         else System.out.println("El número " +numero+ " es par");


    }
}
