package proyectos;
import java.util.Scanner;

public class proyecto8 {
    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);
        double saldo = 500000;
        int opcion = -1;

        while (opcion != 0){
            System.out.println("0.Salir 1.Consultar saldo 2.Depositar 3.Retirar");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Adios");
                    break;
                case 1:
                    System.out.println("Su saldo actual es: " + saldo);
                    break;
                case 2:
                    System.out.println("Indique la cantidad de su deposito");
                    double deposito = teclado.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Su nuevo saldo es: " +  saldo);
                    } else {
                        System.out.println("La cantidad debe ser mayor que 0");
                    }
                    break;
                case 3:
                    System.out.println("Indique la cantidad que desea Retirar");
                    double retiro = teclado.nextDouble();

                    if (retiro <= 0) {
                        System.out.println("La cantidad debe ser mayor que 0");
                    } else if (retiro > saldo) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldo -= retiro;
                        System.out.println("Su saldo restante es de: " + saldo);
                    }
                    break;
                default:
                    System.out.println("Opcion no valida");
                break;
            }
        }
    }
}
