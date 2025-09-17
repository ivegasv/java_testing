package ejercicios;

//declara variables y mostrarlos en pantalla


import java.util.Scanner;

public class VariableEnteroStringDouble {

    public static void main(String args[]){

    int entero;
    double decimal;
      String cadena;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingresa un numero entero:");
        entero= scanner.nextInt();
        System.out.println("Ingresa un numero decimal:");
        decimal=scanner.nextDouble();

        Scanner scanner1=new Scanner(System.in);
        System.out.println("Ingresa un String o cadena:");
        cadena=scanner1.nextLine();


        // Mostrar en pantalla los valores

        System.out.println("El número entero es:"+ entero);
        System.out.println("El número decimal es:"+ decimal);
        System.out.println("La cadena es:"+ cadena);


    }
}
