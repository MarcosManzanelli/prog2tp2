package prog2tp2;

import java.util.Scanner;

public class calculoPrecioFinal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioBase, descuento, impuesto, precioFinal;
        
        System.out.print("Ingrese el precio base del producto: ");
        precioBase = Double.parseDouble(input.nextLine());
        
        System.out.print("Ingrese el impuesto en porcentaje: ");
        impuesto = Double.parseDouble(input.nextLine());
        
        System.out.print("Ingrese el descuento en porcentaje: ");
        descuento = Double.parseDouble(input.nextLine());
        
        precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        
        System.out.print("El precio final del producto es: " + precioFinal);
    }
    static double calcularPrecioFinal(double precioBase, double impuesto, double descuento){
        return precioBase + (precioBase * (impuesto / 100)) - (precioBase * (descuento / 100));
    }
    
}


