import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class EstructurasEjercicios {
    public static void main(String[] args) {
        
        int[] primer = new int[5];
        System.out.println(primer.length);

        System.out.println(primer[1]);
        primer[1] = 1;
        System.out.println(primer[1]);

        ArrayList<String> vacio = new ArrayList<>();
        vacio.add("Andres");
        vacio.add("Marco");
        vacio.add("Jeferson");
        vacio.add("eliminado");
        vacio.remove("eliminado");

        var eliminacion = new HashSet<>();
        eliminacion.add(1);
        eliminacion.add(2);
        eliminacion.add(2);
        eliminacion.add(3);
        eliminacion.remove(1);

        HashMap<String, Integer> numbers = new  HashMap<>();
        numbers.put("Andres", 30018);
        numbers.put("Marco", 30017);
        numbers.put("Jeferson", 30016);
        numbers.replace("Marco", 30019);
        numbers.remove("Andres");

        String[] nombres = {"Andres", "Marco", "Jeferson"};
        ArrayList<String> lista = new ArrayList<>(Arrays.asList(nombres));
        HashSet<String> conjunto = new HashSet<>(lista);
        HashMap<String, String> mapa = new HashMap<>();
        for (String nombre : conjunto) {
            mapa.put(nombre, nombre);  
        }


    }
}
