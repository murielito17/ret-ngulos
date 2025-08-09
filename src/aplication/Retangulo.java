package aplication;

import entites.Retangle;
import java.util.Locale;
import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args){

        Scanner sc =new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Retangle retangle = new Retangle();

        System.out.println("Enter rectangle width and height: ");
        retangle.width = sc.nextDouble();
        retangle.heith = sc.nextDouble();



        System.out.printf("AREA: %.2f%n",retangle.area());
        System.out.printf("PERIMETER: %.2f%n",retangle.Perimeter());
        System.out.printf("DIAGONAL: %.2f%n",retangle.Diagonal());


        sc.close();
    }

}
