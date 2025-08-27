package prog2tp2;

import java.util.Scanner;

public class mayorDeTres {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2, num3;
        
        System.out.print("Ingrese tres números para conocer el mayor\nIngrese el primer número: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese el segundo número: ");
        num2 = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese el tercer número: ");
        num3 = Integer.parseInt(input.nextLine());
        
        if (num1 > num2 && num1 > num3) {
            System.out.println(num1 + " es mayor que " + num2 + " " + num3);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println(num2 + " es mayor que " + num1 + " " + num3);
        } else {
            System.out.println(num3 + " es mayor que " + num1 + " " + num2);
        }   
    }
    
}
