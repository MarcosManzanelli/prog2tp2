package prog2tp2;

public class impresionRecursivaDeArrays {

    public static void main(String[] args) {
        double[] precios = {199.99, 299.5, 149.75, 399, 89.99};
        System.out.println("Precios originales: ");
        mostrarPreciosRecursivos(precios, 0);
        precios[2] = 129.99;
        System.out.println("Precios modificados: ");
        mostrarPreciosRecursivos(precios, 0);
        
    }
    
    static void mostrarPreciosRecursivos(double[] precios, int indice){
        if (indice < precios.length){
            System.out.println("Precios: $" + precios[indice]); 
            mostrarPreciosRecursivos(precios, indice + 1);
        }
    }
}
