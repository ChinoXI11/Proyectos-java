import java.util.ArrayList;
import java.util.Scanner;

public class practica {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Ingrese su calificacion de 0 a 100: ");
        int calificacion = teclado.nextInt();
        if (calificacion >= 90 && calificacion <= 100) {
            System.out.println("Excelente.");
        } else if (calificacion >= 80 && calificacion <= 89) {
            System.out.println("Muy bueno.");
        } else if (calificacion >= 70 && calificacion <= 79) {
            System.out.println("Bueno.");
        } else if (calificacion >= 60 && calificacion <= 69) {
            System.out.println("Aprobado.");
        } else if (calificacion >= 0 && calificacion <= 59) {
            System.out.println("Reprobado.");
        } else {
            System.out.println("Calificacion invalida.");
        }
     
    

       // 25.
       System.out.println("Indique el numero");
       int entero = teclado.nextInt();
       if (entero > 0) {
        System.out.println("Positivo");
       } else if (entero < 0) {
        System.out.println("Negativo");
       } else {
        System.out.println("El numero es cero");
       }

       // 26.
       int day = 1;
       switch (day) {
        case 1:
            System.out.println("Lunes");
            break;
        case 2:
            System.out.println("Martes");
            break;
        case 3:
            System.out.println("Miercoles");
            break;
        case 4:
            System.out.println("Jueves");
            break;
        case 5:
            System.out.println("Viernes");
            break;
        case 6:
            System.out.println("Sabado");
            break;
        case 7:
            System.out.println("Domingo");
            break;
        default:
            System.out.println("Error");
       }

       // 27.
       int[] notas = {1, 3, 5, 8, 10};
       System.out.println(notas[0]);
       System.out.println(notas[1]);
       System.out.println(notas[2]);
       System.out.println(notas[3]);
       System.out.println(notas[4]);
       System.out.println(notas.length);
       
       // 28.
       ArrayList<String> names = new ArrayList<String>();
       names.add("Andres");
       names.add("Camilo");
       names.add("Marco");
       names.add("Jeferson");
       System.out.println(names.get(1));
       names.set(2, "Zabaleta");
       names.remove(0);
       System.out.println(names.size());

       teclado.close();
    }  
}
