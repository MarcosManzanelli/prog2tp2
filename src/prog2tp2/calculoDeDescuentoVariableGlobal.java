package prog2tp2;

import java.util.Scanner;

public class calculoDeDescuentoVariableGlobal {

    static double descuentoEspecial = 0.10;
    
    static double calcularDescuentoEspecial(double precio){
        return precio - (precio * descuentoEspecial);
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioBase, descuentoAplicado, precioFinal;
        
        System.out.print("Ingrese el precio del producto: ");
        precioBase = Double.parseDouble(input.nextLine());
        
        descuentoAplicado = precioBase * descuentoEspecial;
        
        precioFinal = calcularDescuentoEspecial(precioBase);
        
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado + "\nEl precio final con descuento es: " + precioFinal);
    }
    
}
