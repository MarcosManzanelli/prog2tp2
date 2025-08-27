package prog2tp2;

import java.util.Scanner;

public class calcularCostoEnvioYTotalCompra {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double peso, precioBase, costoEnvio, precioFinal;
        String zona;
        
        System.out.print("Ingrese el precio del producto: ");
        precioBase = Double.parseDouble(input.nextLine());
        
        System.out.print("Ingrese el peso del paquete en kg: ");
        peso = Double.parseDouble(input.nextLine());
        
        System.out.print("Ingrese la zona de envío (nacional / internacional): ");
        zona = input.nextLine();
        
        costoEnvio = calcularCostoEnvio(peso, zona);
        precioFinal = calcularTotalCompra(precioBase, costoEnvio);
        
        System.out.print("El costo de envio es: " + costoEnvio + "\nEl total a pagar es: " + precioFinal);
    }
    
    static double calcularCostoEnvio(double peso, String zona){
        if (zona.equalsIgnoreCase("Nacional")) {
            return 5 * peso;
        } else{
            return 10 * peso;
        }
    }
    static double calcularTotalCompra(double precioProducto, double costoEnvio){
        return precioProducto + costoEnvio;
    }
}
