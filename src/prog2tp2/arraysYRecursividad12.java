package prog2tp2;

public class arraysYRecursividad12 {

    public static void main(String[] args) {
        double[] precios = {199.99, 299.5, 149.75, 399, 89.99};
        System.out.println("Precios originales: ");
        for (int i = 0; i < precios.length; i++) {
            System.out.println("Precio: $" + precios[i]);
        }
        precios[2] = 129.99;
        System.out.println("Precios modificados: ");
        for (int i = 0; i < precios.length; i++) {
            System.out.println("Precio: $" + precios[i]);
        }
    
    }
}
