import java.util.Scanner;

public class proyecto2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("0.Salir 1.Celsius a Fahrenheit 2.Fahrenheit a Celsius");
            opcion = teclado.nextInt();


            if (opcion == 0) {
                break;
            }

            if (opcion < 0 || opcion > 2) {
                System.out.println("Opcion no valida");
                continue;
            } 

           
         System.out.println("Ingrese la temperatura");
         double num1 = teclado.nextDouble();
         
            // 5. Calcula segun la opcion y muestra el resultado
            switch (opcion) {
                case 1:
                    System.out.println("La temperatura en grados Fahrenheit es: " + (num1 * 9 / 5 + 32));
                    break;
                case 2:
                    System.out.println("La temperatura en grados Celsius es: " + (num1 - 32) * 5 / 9);
                    break;
            
                default:
                    break;
            }
        }

        System.out.println("Adios");
        teclado.close();
    }
}
