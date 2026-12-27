import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class a06_EstructuraDeDatos {
    public static void main(String[] args) {
        
        // Estructura de datos
     // sirve para almacenar mas de un dato, como por ejemplo todos los nombres o todas las notas de un salon de clase
     
     // Array
     // Declaracion y creacion
     
     int[] numbers = new int[3]; // se declara con un [] y dentro de new int[] va la longitud de la caja de enteros 
     System.out.println(numbers); // si lo imprimimos normal dara el valor de la subdireccion de datos, si le agregamos el length() dara la longitud
     System.out.println(numbers.length); // dara 3

     String[] names = {"Andres", "Castro", "chino"};
     System.out.println(names); // los datos estan indexados y cada dato tiene su indice, Andres como es el primero es el indice 0
     System.out.println(names.length); // dara 3

     boolean[] booleans = new boolean[5];
     System.out.println(booleans[3]); // dara false por defecto
     System.out.println(booleans.length); // dara 5

     // Acceso 

     System.out.println(numbers[0]); // imprimira el numero 0 por defecto con los 3 indices, la longitud es 3 entonces los indices son 0, 1 y 2 si imprimo el indice 3 dara error

     System.out.println(names[1]); // para acceder al dato que quiero debo colocar el indice dentro de name[]

     // Modificacion

     numbers[0] = 1; // ahora el indice 0 vale 1
     numbers[1] = 11; // ahora el indice 0 vale 11
     System.out.println(numbers[0]); // dara 1
     System.out.println(numbers[1]); // dara 11
     System.out.println(numbers[2]); // dara 0 por defecto porque no se le asigna un valor
     // si imprimimos el numbers[3] dara error porque el indice llega hasta 2
     // si le damos valor al indice 3 con numbers[3] = dara error tambien

     System.out.println(names[2]); // imprimira Chino porque se esta imprimiendo antes de que se cambie el valor del indice 2
     names[2] = "camilo"; // ahora el indice 2 vale camilo
     System.out.println(names[2]); // imprimira camilo y no Chino

     // no se pueden eliminar datos pero se pueden darle el valor de null , pero la longitud seguira siendo la misma
     
     System.out.println(names[0]); // dara Andres porque se esta imprimiendo antes de cambiarles el valor de name[0]
     System.out.println(names.length); // dara 3
     names[0] = null;
     System.out.println(names[0]); // // ahora dara null
     System.out.println(names.length); // la longitud seguira dando 3
     
     // ArrayList o listas: es una solucion un poco mas flexible que la de array
     
     ArrayList<String> names2 = new ArrayList<>(); // le estoy indicando que es una lista de texto
     var number = new ArrayList<Integer>(); // tambien se puede usar el var, pero al incertar el tipo de dato debe ser tipo clase
     
     // tamaño de la lista
     // size() sirve para saber el tamaño de la lista o la cantidad de datos que tiene
     System.out.println(names2.size()); // dara 0 porque no hay ningun dato en la lista
     
     // Añadir elementos
     // para añadir elementos o datos a la lista se utiliza el .add()
     names2.add("Andres");
     names2.add("Castro");
     names2.add("chino");
     System.out.println(names2.size()); // dara 3 porque se añadieron dos elementos
     System.out.println(names2); // dara los 3 datos de manera ordenada uno por uno

     // Acceder a los elementos
     // para acceder a los datos de la lista se utiliza el .get() , .getFirst() para el primer dato y .getLast() para el ultimo

     System.out.println(names2.getFirst()); // dara Andres porque es el primer dato
     System.out.println(names2.getLast()); // dara chino porque es el ultimo dato
     System.out.println(names2.get(1)); // dara Castro porque es el dato que esta en la pisicon 1

     // modificar los elementos
     // para modificar los elementos tenemos .set(el indice que queremos modificar, por lo que lo queremos cambiar)
     
     names2.set(2, "Camilo");
     System.out.println(names2.getLast()); // ahora al imprimir el indice 2 dara Camilo y no chino

     // Eliminar un valor
     // para eliminar un valor tenemos el .remove()

     names2.remove(2); // se le coloca dentro el indice del dato que queremos eliminar
     // System.out.println(names2.get(2)); // esto dara error porque ya el indice 2 no existe
     System.out.println(names2.size()); // ahora el tamaño de la lista sera 2 y no 3 porque se modifica
     
     // Buscar elementos o ver si contiene algo
     // se utiliza el contains

     System.out.println(names2.contains("Andres")); // dara true porque Andres si esta en la lista
     System.out.println(names2.contains("Camilo")); // dara false porque lo hemos eliminado antes de la lista

     // Limpiar ArrayList
     // para limpiar la lista tenemos el .clear()
     names2.clear();
     System.out.println(names2.size()); // dara cero porque ya no hay ningun dato en la lista

     // sets 
     // sirve para acceder a los datos de una manera demasiado rapida
     
     // Declaracion y creacion
     // es casi igual de al de ArrayList pero se remplaza por HashSet
     HashSet<String> names3 = new HashSet<>();
     var numbers2 = new HashSet<Integer>();
     
     // Tamaño: al igual que el ArrayList se utiliza el .size()
     System.out.println(names3.size()); // dara cero porque todavia no se le añaden valores

     // Añadir elemento: tambien se utiliza el .add()
     numbers2.add(1);
     numbers2.add(2);
     numbers2.add(3);
     numbers2.add(4);
     
     names3.add("Andres");
     names3.add("Camilo");
     names3.add("Chino");
     names3.add("Marco");
     names3.add("Andres"); // como este valor ya existe, no lo imprimira y hara como que no exite
     System.out.println(names3.size()); // dara 4 porque ahora tiene 4 datos
     System.out.println(names3); // como a los sets no les importan el orden imprimira los 4 de manera desordenada
     
     // Para buscar datos: tambien se utiliza el .contains() , como no existen los indices se indica el valor directamente
     System.out.println(names3.contains("Andres")); // dara true

     // Para eliminar: tambien se utiliza el .remove()
     names3.remove("Andres"); // pero tambien indicandole el valor directamente porque no existen los indices en los sets
     System.out.println(names3.size()); // dara 3 porque eliminamos 1 de los 4 datos
     System.out.println(names3.contains("Andres")); // ahora dara false porque este dato ya no existe

     // Conjuntos
     // al yo tener dos sets iguales como dos sets de String con .addAll()
     HashSet<String> paises = new HashSet<>();
     paises.add("Rusia");
     paises.add("China");
     paises.add("Japon");
     paises.add("Korea del sur");
     paises.add("Chino"); // como ya el conjunto de names3 tiene este dato, solo imprime uno 

     // puedo juntar este conjunto de paises con el conjunto de nombres con .addAll()
      names3.addAll(paises); // ahora el conjunto names3 tambien tiene los datos de paises
     System.out.println(names3);
     
     // para eliminar todos los datos de un conjunto tenemos el .removeAll()
     // names3.removeAll(paises); // ahora se eliminaron los datos de paises del conjunto names3
     System.out.println(names3); // si habia un dato que se repetia en los dos conjuntos, lo eliminara de los dos conjuntos

     // Para los datos en comun se utiliza el .retainAll()
     names3.retainAll(paises); // solo se imprimira los datos que los conjuntos no tienen en comun porque con .addAll() habiamos duplicado
     System.out.println(names3); // como ambos conjuntos tienen "Chino" solo imprimira Chino
     // .retainAll() funciona si no usamos .addAll() ni .removeAll()
    
     // maps
     // a diferencia de los Array, list y sets, los mapas son pares de valores, clave valor
     // entonces no tenemos que acabar diciendo cual es el tipo de dato para el mapa
     // solo para uno de los elementos, si no que tenemos que indicar de que tipo de dato
     // va a ser la clave y de que tipo de dato va a ser el valor

     // Declaracion y creacion
     HashMap<String, String> names4 =  new  HashMap<>();
     var numbers3 = new HashMap<Integer, String>();

     // tamaño
     // se utiliza el .size()
     System.out.println(names4.size()); // dara cero porque no tiene elementos

     // Añadir valores
     // se utiliza el .put() e introduciendoles clave, valor
     names4.put("Andres", "andres@gmail.com");
     names4.put("castro", "castro@gmail.com");
     names4.put("chino", "chino@gmail.com");
     System.out.println(names4.size()); // ahora dara 3
     System.out.println(names4); // dara todas las claves con sus valores

     // Acceder a los datos
     // para acceder a los datos se usa .get() introduciendo la clave del valor que queremos
     System.out.println(names4.get("Andres")); // imprimira el valor de Andres que es andres@gmail.com
     System.out.println(names4.get("castro")); // imprimira el valor de castro que es castro@gmail.com
     System.out.println(names4.get("chino")); // imprimira el valor de chino que es chino@gmail.com

     // verificar elementos
     // para verificar si tiene un elemento o no se usan dos operaciones
     // .containsKey() para las claves
     // containsValue() para los valores
     System.out.println(names4.containsKey("Andres")); // dara true
     System.out.println(names4.containsKey("camilo")); // dara false

     System.out.println(names4.containsValue("chino@gmail.com")); // dara true

     // eliminar elementos
     // se utiliza .remove() y se le introduce la clave que queremos eliminar
     names4.remove("Andres");
     System.out.println(names4.size()); // ahora dara 2 porque eliminamos un valor

     // limpiar el mapa
     // para limpiar el mapa se utiliza .clear()
     names4.clear();
     System.out.println(names4); // no dara ningun elemento porque se limpio el mapa
     System.out.println(names4.size()); // ahora dara 0 porque ya no tenemos ningun elemento

     // Modificar o remplazar elementos
     names4.put("Andres", "andres@gmail.com"); // .put() sirve para agregar y cambiar datos
     names4.put("Andres", "andrescamilo@.com"); // ahora la claves Andres imprimira andrescamilo@.com
     System.out.println(names4.get("Andres"));

     // para reemplazar elementos que existen con anterioridad se usa el .replace()
     names4.replace("chino", "chino@gmaiñ.com"); // lo va a ignorar porque este elemento fue eliminado antes
     System.out.println(names4.get("chino")); // dara null porque esa clave ya no existe

     // para añadir valores solo si no existian antes se utiliza .putIfAbsent()
     names4.putIfAbsent("chino", "chino@gmail.com");
     System.out.println(names4.get("chino")); // ahora el valor si existe porque al borrarlo lo toma como que no existia de antes

     // Comprobar si esta vacio o no
     // se utiliza .isEmpty()
     System.out.println(names4.isEmpty()); // dara false porque el mapa no esta vacio


     // como tranformar un Array a ArrayList, despues a un Hashset y finalmente a un HashMap

     // Array
     String[] nombres = {"Andres", "Jeferson", "Marco"};

     // Array a ArrayList
     // metemos nombres dentro de los parentesis de Arrays.asList() dentro de los parentesis de ArrayList<>() 
     ArrayList<String> lista = new ArrayList<>(Arrays.asList(nombres));

     // ArrayList a HashSet 
     // metemos lista dentro de los parentesis de HashSet<>()
     HashSet<String> conjunto = new HashSet<>(lista);
     // el HashSet elimina automaticamente los valores repetidos

     // HashSet a HashMap
     // creamos un mapa vacio
     HashMap<String, String> mapa = new  HashMap<>();
     // y usamos for - each
     for (String nombre : conjunto) { // colocamos el tipo de dato antes del Array, en este caso String
      mapa.put(nombre, nombre);
     }
    }
}
