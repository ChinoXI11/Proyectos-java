import java.util.HashMap;
import java.util.Scanner;
public class Registro {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Coloque su Nombre:  ");
        String names = teclado.nextLine();
        System.out.println("Indique su codigo de estudiente");
        int codes = teclado.nextInt();
        System.out.println("Escriba su edad");
        int edad = teclado.nextInt();

        if (edad >= 18) {
            System.out.println("El usuario es mayor de edad");
        } else {
            System.out.println("El usuario es menor de edad");
        }
        
        
        HashMap<Integer, String> datos = new HashMap<>();
        datos.put(codes,  names);

        
        System.out.println("Busca tu nombre con tu codigo: ");
        System.out.println(datos.get(teclado.nextInt()));
        System.out.println(datos);
        System.out.println(datos.isEmpty());


        System.out.println("opciones");
        System.out.println("1. Continuar");
        System.out.println("2. Modificar");
        System.out.println("3. Eliminar registro");
        int opciones = teclado.nextInt();

        if (opciones == 1) {
            System.out.println("Bienvenido");
        } else if (opciones == 2) {
            System.out.println("Mas opciones");
            System.out.println("Que deseas Modificar: ");
            System.out.println("4. Modificar Nombre");
            System.out.println("5. Modificar Codigo");
        } else if (opciones == 3) {
            datos.remove(codes);
            System.out.println("Registro eliminado");
        } else {
            System.out.println("Error");
        } 

        int opciones2 = teclado.nextInt();
        if (opciones2 == 4) {
            System.out.println("Escriba su nuevo Nombre");
            String nuevonombre = teclado.nextLine();
            teclado.nextLine();
            datos.replace(codes, nuevonombre);
            System.out.println(datos);
        } else if (opciones2 == 5) {
            System.out.println("Escriba su nuevo codigo");
            int nuevocodigo = teclado.nextInt();
            teclado.nextInt();
            datos.replace(nuevocodigo, names);
            System.out.println(datos);
        }
        teclado.close();
        
   }
}
