package prog2tp2;

import java.util.Scanner;

public class validacionNota {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nota;
        
        do {            
            System.out.print("Ingrese una nota(entre 0 y 10): ");
            nota = Integer.parseInt(input.nextLine());
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida");
            }
        } while (nota < 0 || nota > 10);
        
        System.out.print("Nota guardada exitosamente.");
    }
    
    
}
