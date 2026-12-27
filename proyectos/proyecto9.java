package proyectos;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class proyecto9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        HashMap<String, Double> notas = new HashMap<>();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("0.Salir 1.Agregar 2.Ver todos 3.Ver promedio general");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 0:
                    System.out.println("Adios");
                    break;
                case 1:
                    System.out.println("Ingrese su nombre");
                    String nombres = teclado.nextLine();
                    System.out.println("Ingrese su nota");
                    double calificacion = teclado.nextDouble();

                    if (calificacion >= 0 && calificacion <= 5) {
                        notas.put(nombres, calificacion);
                    } else {
                        System.out.println("Nota no valida");
                    }
                    break;
                case 2:
                    for (Map.Entry<String, Double> nombre: notas.entrySet()) {
                        double nota = nombre.getValue();
                        System.out.println(nombre.getKey() + "; " + nota);

                        if (nota >= 3) {
                            System.out.println("Aprobado");
                        } else {
                            System.out.println("Reprobado");
                        }
                    }
                    break;
                case 3:
                    if (notas.isEmpty()) {
                        System.out.println("No hay estudiantes todavia");
                    } else {
                        double suma = 0;
                        for (double nota : notas.values()){
                            suma += nota;
                        }
                            System.out.println("El promedio general es: " + (suma / notas.size()));   
                    }
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}
