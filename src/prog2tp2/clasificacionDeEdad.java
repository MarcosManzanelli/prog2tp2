package prog2tp2;

import java.util.Scanner;

public class clasificacionDeEdad {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int edad;
        
        System.out.print("Ingrese su edad: ");
        edad = Integer.parseInt(input.nextLine());
        
        if (edad >= 0 && edad < 12) {
            System.out.print("Niño");
        } else if (edad >= 12 && edad < 18 ) {
            System.out.print("Adolescente");
        } else if (edad >= 18 && edad < 60) {
            System.out.print("Adulto");
        } else if (edad >= 60) {
            System.out.print("Adulto mayor");
        } else {
            System.out.print("Ingrese la edad correctamente");
        }
    }
    
}
