package proyectos;
import java.util.Random;
import java.util.Scanner;


public class proyecto5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random azar = new Random();

        int secreto = azar.nextInt(100) + 1;
        int intentos = 0;
        int contador = 0;

        while (intentos != secreto) {
            System.out.println("Escribe un numero");
            intentos = teclado.nextInt();
            contador++;

            if (intentos < secreto) {
                System.out.println("El numero secreto es mayor");
            } else if (intentos > secreto) {
                System.out.println("El numero secreto es menor");
            }
        }
        System.out.println("Felicitaciones, encontraste el numero");
        System.out.println("Numero de intentos: " + contador);
    }
}
