package proyectos;
import java.util.Scanner;

public class proyecto3 {
    public static void main(String[] args) {
        

        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("0. Salir");
            System.out.println("1. Pesos Colombianos a Dolar");
            System.out.println("2. Dolares a Pesos Colombianos");
            System.out.println("3. Pesos Colombianos a Euros");
            System.out.println("4. Euros a Pesos Colombianos");
            System.out.println("5. Dolar a Euro");
            System.out.println("6. Euros a Dolar");
            opcion = teclado.nextInt();


            if (opcion == 0) {
                break;
            }

            if (opcion < 0 || opcion > 6) {
                System.out.println("Opcion no valida");
                continue;
            } 

           
         System.out.println("Ingrese la Cantidad");
         double num1 = teclado.nextDouble();

         if (num1 < 0) {
            System.out.println("El numero es negativo");
            continue;
         }

         final double PESOS_POR_DOLAR = 3405.01;
         final double PESOS_POR_EURO = 3651.70;
         
            
            switch (opcion) {
                case 1:
                    System.out.println("La cantidad de " + num1 + " Pesos Colombianos, en Dolares es igual a: " + (num1 / PESOS_POR_DOLAR));
                    break;
                case 2:
                    System.out.println("La cantidad de " + num1 + " Dolares, en Pesos Colombianos es igual a: " + (num1 * PESOS_POR_DOLAR) );
                    break;
                case 3:
                    System.out.println("La cantidad de " + num1 + " Pesos Colombianos, en Euros es igual a: " + (num1 / PESOS_POR_EURO));
                    break;
                case 4:
                    System.out.println("La cantidad de " + num1 + " Euros, en Pesos colombianos es igual a: " + (num1 * PESOS_POR_EURO));
                    break;
                case 5:
                    System.out.println("La cantidad de " + num1 + " Dolares, en Euros es igual a: " + (num1 * PESOS_POR_DOLAR / PESOS_POR_EURO));
                    break;
                case 6:
                    System.out.println("La cantidad de " + num1 + " Euros, en Dolares es igual a: " + (num1 * PESOS_POR_EURO / PESOS_POR_DOLAR));
                    break;
                default:
                    break;
            }
        }

        System.out.println("Adios");
        teclado.close();
    }
}
