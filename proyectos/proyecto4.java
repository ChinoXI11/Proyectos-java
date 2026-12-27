package proyectos;
import  java.util.Random;
import java.util.Scanner;

public class proyecto4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%";
        Random azar = new Random();
        
        System.out.println("De cuantos caracteres quieres que sea la contraseña");
        int longitud = teclado.nextInt();

        if (longitud < 8) {
            System.out.println("La contraseña debe tener al menos 8 caracteres");
            return ;
        }

        String contrasena = "";  

        for (int i = 0; i < longitud; i++) {
         int numero = azar.nextInt(caracteres.length());
         char letra = caracteres.charAt(numero);         
          contrasena += letra;                           
        }
        
        System.out.println("Tu contraseña es: " + contrasena);
        
    }
}
