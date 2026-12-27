package proyectos;
import java.util.ArrayList;
import java.util.Scanner;

public class proyecto6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> tareas = new ArrayList<>();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("0.Salir 1.Agregar 2.Ver 3.Eliminar");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 0:
                    System.out.println("Adios");
                    break;
                case 1:
                    System.out.println("Diga su nueva tarea");
                    tareas.add(teclado.nextLine());
                    break;
                case 2:
                    for (int i = 0; i < tareas.size(); i++) {
                    System.out.println((i + 1) + ". " + tareas.get(i));
                    }
                    break;
                case 3:
                    System.out.println("Diga el numero de la tarea que desea ELIMINAR");
                    int posicion = teclado.nextInt() - 1;

                    if (posicion >= 0 && posicion < tareas.size()) {
                        tareas.remove(posicion);
                        System.out.println("Tarea ELIMINADA");
                    } else {
                        System.out.println("Esa tarea no existe");
                    }
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}
