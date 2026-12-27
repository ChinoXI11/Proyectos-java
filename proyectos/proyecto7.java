package proyectos;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class proyecto7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

                
        HashMap<String, String> contactos = new HashMap<>();
        int opcion = -1;


        while (opcion != 0) {
            System.out.println("0.Salir  1.Agregar  2.Buscar  3.Ver todos  4.Eliminar");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
             case 0:
                System.out.println("Adios");
                break;
             case 1:
                System.out.println("Escriba el Nombre");
                String nombre = teclado.nextLine();
                System.out.println("Escriba el Numero");
                String numero = teclado.nextLine();
                contactos.put(nombre, numero);
                break;
             case 2:
                System.out.println("Nombre que busca");
                String buscando = teclado.nextLine();
                if (contactos.containsKey(buscando)) {
                    System.out.println(contactos.get(buscando));
                } else {
                    System.out.println("No existe ese contacto");
                }
                break;
             case 3:
                for (Map.Entry<String, String> contacto: contactos.entrySet()) {
                System.out.println(contacto.getKey() + ": " + contacto.getValue());
                }
                break;
             case 4:
                System.out.println("Diga el nombre que desea ELIMINAR");
                String borrar = teclado.nextLine();
                if (contactos.containsKey(borrar)) {
                    contactos.remove(borrar);
                    System.out.println("Contacto ELIMINADO");
                } else {
                    System.out.println("No existe ese contacto");
                }
                break;
             default:
                System.out.println("Opcion no valida");
                break;
            }
        }
    }
}
