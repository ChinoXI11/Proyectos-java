package proyectos;
import java.util.Scanner;

public class proyecto1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);



        int decide = -1;
        while (decide != 0) {
             System.out.println("0.Salir " + "1.Suma " + "2.Resta " + "3.Multiplicacion " + "4.Division " + "5.Resto " );
             decide = teclado.nextInt();

            if (decide == 0) {
                break;
            }

            if (decide < 0 || decide > 5) {
                System.out.println("Opcion no valida");
                continue;
            } 

         System.out.println("Ingrese el primer numero");
         double num1 = teclado.nextDouble();
         System.out.println("Ingrese el segundo numero");
         double num2 = teclado.nextDouble();

         if ((decide == 4 || decide == 5) && num2 == 0) {
            System.out.println("No se puede dividir entre 0");
            continue;
         }

         switch (decide) {
            case 1:
                System.out.println(num1 + num2);
                break;
            case 2:
                System.out.println(num1 - num2);
                break;
            case 3:
                System.out.println(num1 * num2);
                break;
            case 4:
                System.out.println(num1 / num2);
                break;
            case 5:
                System.out.println(num1 % num2);
                break;
            default:
                break;
          }
        }

        System.out.println("Adios");
        teclado.close();
       
    }
}
