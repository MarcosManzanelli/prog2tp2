package prog2tp2;

import java.util.Scanner;

public class contadorPosNegYCeros {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, pos = 0, neg = 0, ceros = 0;
        
        for (int i = 0; i < 10; i++) {
            
            System.out.print("Ingrese un número entero(hasta 10): ");
            num = Integer.parseInt(input.nextLine());
            
            if (num < 0 ) {
                neg = neg + 1;
            } else if (num > 0) {
                pos = pos+1;
            } else {
                ceros = ceros+1;
            }
        }
        System.out.println("Resultados:\nPositivos: " + pos + "\nNegativos: " + neg + "\nCeros: " + ceros);
    }
    
}
