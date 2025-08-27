package prog2tp2;

import java.util.Scanner;

public class calculadoraDeDescuento {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precio;
        char categoria;
        
        System.out.print("Ingrese el precio del producto: ");
        precio = Double.parseDouble(input.nextLine());
        System.out.print("Ingrese la categoría del producto(A, B o C): ");
        categoria = input.next().charAt(0);
        
//        if (categoria == 'A' || categoria == 'a') {
//            System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 10%, le quedaría un total de " + (precio -(precio * 0.10)));
//        } else if (categoria == 'B' || categoria == 'b') {
//            System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 15%, le quedaría un total de " + (precio -(precio * 0.15)));
//        } else if (categoria == 'C' || categoria == 'c') {
//            System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 20%, le quedaría un total de " + (precio -(precio * 0.20)));
//        } else {
//            System.out.print("Categoría erronea.");
//        }
        
        switch (categoria) {
            case 'A':
            case 'a':
                System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 10%, le quedaría un total de " + (precio -(precio * 0.10)));
                break;
            case 'B':
            case 'b':
                System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 15%, le quedaría un total de " + (precio -(precio * 0.15)));
                break;
            case 'C':
            case 'c':
                System.out.print("Su producto con el valor de " + precio + " tiene un descuento del 20%, le quedaría un total de " + (precio -(precio * 0.20)));
                break;
            default:
                System.out.print("Categoría erronea.");
        }
      
        
    }
    
}
