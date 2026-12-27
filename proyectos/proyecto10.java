package proyectos;
import java.util.Scanner;
public class proyecto10 {
    public static void main(String[] args) throws InterruptedException {
      Scanner teclado = new Scanner(System.in);

      System.out.println("0.Salir 1.Temporizador 2.Cronometro");
      int opcion = -1;

      while (opcion != 0) {
        opcion = teclado.nextInt();

        int segundos = 0;
        switch (opcion) {
            case 0:
                System.out.println("Adios");
                break;
            case 1:
                System.out.println("Cuantos segundos");
                segundos = teclado.nextInt();
                System.out.println("Contando " + segundos + " segundos");

                for (int i = segundos; i > 0; i--) {
                int minutos = i / 60;
                int resto = i % 60;
                System.out.println(String.format("%02d:%02d", minutos, resto));
                Thread.sleep(1000);
            }
               System.out.println("Tiempo");
                break;
            case 2:
                System.out.println("Hasta cuantos segundos");
                segundos = teclado.nextInt();
                
                for (int i = 0; i <= segundos; i++) {
                int minutos = i / 60;
                int resto = i % 60;
                System.out.println(String.format("%02d:%02d", minutos, resto));
                Thread.sleep(1000);
                }
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
      }
    }
}
