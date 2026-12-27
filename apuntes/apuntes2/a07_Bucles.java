import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class a07_Bucles {
    public static void main(String[] args) {
        
     // Loops, ciclos o Bucles
     // Sirven para ejecutar un mismo bloque de codigo varias veces, para no repetir la ejecucion de manera infinita se marca un criterio

     //por ejemplo quiero repetir el nombre Andres 4 veces
     System.out.println("Andres");
     System.out.println("Andres");
     System.out.println("Andres");
     System.out.println("Andres");
     // esta es la manera simple, esta manera tiende a que haya mas posibilidad a errores

     // for
     //sirve para controlar por contador, dentro va el criterio

     for (int criterio = 0 ; criterio < 5; criterio++) {   // cada vez que se ejecute criterio se incrimentara en 1
        System.out.println("Andres");
     };
     // dentro va el criterio, que tiene que pasar para que se ejecute, se va a ejecutar cada que criterio vale 0
     // para que no se imprima de manera infinita hay que variarlo, como por ejemplo, incrementandolo

     // for en un Array
     String[] apodos = {"Andres", "Chino", "Castro"};
     for (int index = 0; index < apodos.length; index++){ // imprimira el Array cada vez que index sea menor que la longitud del Array, por si al Array se le agregan mas valores despues
      System.out.println(apodos[index]); // se imprime el Array con index adentro
     };
     
     // for each
     // sirven para las estructuras, como los Array, ArralyList, HashSet y HashMap

    for (String apodo : apodos) {
      System.out.println(apodo);
    }

    HashSet<Integer> cantidades = new HashSet<>();
    cantidades.add(1);
    cantidades.add(2);
    cantidades.add(3);
    cantidades.add(4);
    for (Integer cantidad : cantidades) {
      System.out.println(cantidad);
    }

    HashMap<String, String> correos = new HashMap<>();
    correos.put("Andres", "andres@gmail.com");
    correos.put("Chino", "chino@gmail.com");
    correos.put("Barrios", "barrios@gmail.com");
    for (Map.Entry<String, String> correo: correos.entrySet()) { // para el mapa se usa Map.Entry y los tipos de datos, y se utiliza .entrySet
      System.out.println(correo.getKey()); // dara solo las claves, en este caso los nombres
      System.out.println(correo.getValue()); // dara solo los valores, en este caso los correos
    }

    // while

    int index = 0;
    while (index < 5) {
      System.out.println("Andres");
      index++;
    }

    // while  con Array
    index = 0;
    while (index < apodos.length) {
      System.out.println(apodos[index]);
      index++;
    }

    // ahora quiero ejecutar en el momento en el que encuentre Barrios se detenga
    index = 0;
    while (index < apodos.length) {
      System.out.println(apodos[index]);
      if (apodos[index].equals("Chino")) {
        index++;
        break;
      }
    index++;
    }



    }
}
