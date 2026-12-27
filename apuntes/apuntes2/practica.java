import java.util.ArrayList;
import java.util.HashMap;

public class practica {
    public static void main(String[] args) {
        String nombre = "Andres";
        int edad = 18;
        final String CIUDAD = "Cartagena";
        System.out.println(String.format("Hola soy %s, tengo %d años y vivo en %s", nombre, edad, CIUDAD));

        int age = 18;
        if (age < 18 && age >= 0) {
            System.out.println("Menor de edad");
        } else if (age >= 18 && age <= 59) {
            System.out.println("Adulto");
        } else if (age >= 60) {
            System.out.println("Adulto Mayor");
        } else {
            System.out.println("No es una edad valida");
        }

        String a = " Programacion en java ";
        System.out.println(a.trim());
        System.out.println(a.toUpperCase());
        System.out.println(a.length());
        System.out.println(a.charAt(0));
        System.out.println(a.charAt(a.length() - 1));
        System.out.println(a.contains("java"));

        ArrayList<String> lista = new ArrayList<>();
        lista.add("Arroz");
        lista.add("Tomate");
        lista.add("Carne");
        lista.set(1, "Huevos");
        lista.remove(0);
        System.out.println(lista);
        System.out.println(lista.size());

        HashMap<String, Double> notas = new HashMap<>();
        notas.put("Estudiante 1", 2.5);
        notas.put("Estudiante 2", 3.0);
        notas.put("Estudiante 3", 5.0);
        System.out.println(notas.get("Estudiante 1"));
        
        double pasa = notas.get("Estudiante 1");
        if (pasa >= 3 && pasa <= 5) {
            System.out.println("Aprobado");
        } else if (pasa >= 0) {
            System.out.println("Reprobado");
        } else {
            System.out.println("No es una nota valida");
        }

        notas.putIfAbsent("Estudiante 4", 4.0);

    }
}
