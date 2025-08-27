package prog2tp2;

import java.util.Scanner;

public class sumaDePares {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, suma = 0;
        
        System.out.print("Ingrese un número (Solo se sumaran los pares): ");
        num = Integer.parseInt(input.nextLine());
        while (num != 0) {            
            if (num % 2 == 0) {
                suma = suma + num;
            }
            System.out.print("Ingrese otro número (Para salir digite \"0\"): ");
            num = Integer.parseInt(input.nextLine());
        }
        System.out.println("La suma de sus números pares es: " + suma);
    }
    
}
