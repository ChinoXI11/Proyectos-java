import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Apuntes {
    public static void main(String[] args){
     
     
     System.out.println("Hola mundo");
     System.out.println("Soy Andres camilo");
     System.out.println("Tengo 18 años");
     System.out.println("Soy de un pueblo cerca de cartagena");
     

     //-----------------------------------------------------------------------------------------------------------------------------------------------

     
     // Variables y constantes

     // Variables

     // String es para colocar una variable de tipo texto o cadena de texto e int es para la variable tipo entero
     String name = "Andres Camilo";
     int age = 18;

     System.out.println(name);
     System.out.println(age);

     // constantes
     // final sirve para ponerle como valor final a una variable, no se puede cambiar mas adelante
     final String EMAIL = "andres@gmail.com";
     final int NUM = 19;
     System.out.println(EMAIL);
     System.out.println(NUM);
    
     var email = "andres@gmail.com";
     var num = 19;
     System.out.println(email);
     System.out.println(num);
     

     //-----------------------------------------------------------------------------------------------------------------------------------------------

     
     // tipos de datos primitivos

     // el int sirve para numeros enteros
     int myInt = 18;
     System.out.println(myInt);

     // el double sirve para decimales
     double myDouble = 1.8;
     System.out.println(myDouble);

     // el char sirve para caracteres unicos y se usa la comilla simple''
     char myChar = 'a';
     System.out.println(myChar);

     // el boolean los tipos de datos booleanos siguen la logica comun, es decir verdadero o falso,
     // se pueden convinar para dar resultados verdaderos o falsos 
     boolean myBoolean = true;
     myBoolean = false;
     System.out.println(myBoolean);

     // clases: nos dicen si el tipo de variable clase .getClass() y .getSimpleName

     Integer myInteger = 18; // clase entero
     System.out.println(myInteger.getClass()); // dara class java.lang.Integer
     System.out.println(myInteger.getClass().getSimpleName()); // dara Integer

     Double myDouble2 = 1.8; // clase decimal
     System.out.println(myDouble2.getClass()); // dara class java.lang.Double
     System.out.println(myDouble2.getClass().getSimpleName()); // dara Double

     Boolean myBoolean2 = true;
     myBoolean2 = false;
     System.out.println(myBoolean2.getClass()); // dara class java.lang.Boolean
     System.out.println(myBoolean2.getClass().getSimpleName()); // dara Boolean

     Character myCharacter = 'a';
     System.out.println(myCharacter.getClass()); // dara class.lang.Character
     System.out.println(myCharacter.getClass().getSimpleName()); // dara Character

     String myString = "texto";
     System.out.println(myString.getClass()); // dara class.lang.String
     System.out.println(myString.getClass().getSimpleName()); // dara String

     //-----------------------------------------------------------------------------------------------------------------------------------------------

      
     // operadores

     // aritmeticos: son los que se utilizan para realizar problemas matematicos

     var a = 5;
     var b = 3;

     System.out.println(a + b);
     System.out.println(a - b);
     System.out.println(a * b);
     System.out.println(a / b);
     System.out.println(a % b);    

     // asignacion: Sirven para darle nuevos valores a las variables y el resultado sera el nuevo valor
    
     a += 1; // a = a + 1
     System.out.println(a);

     a -= 1; // a = a - 1
     System.out.println(a);

     a *= 1; // a = a * 1
     System.out.println(a);

     a /= 1; // a = a / 1
     System.out.println(a);

     a %= 1; // a = a % 1
     System.out.println(a);

     // comparacion: Sirven para comparar valores que nos van a devolver verdadero(true) o falso(false)
     
     var x = 5;
     var y = 3;

     System.out.println(x == y); // igual ==
     System.out.println(x == 1); 
     System.out.println(x != y); // distinto !=
     System.out.println(x < y);  // menor <
     System.out.println(x <= y); // menor o igual <=
     System.out.println(x > y);  // mayor >
     System.out.println(x >= y); // mayor o igual >=
     
     // logicos: Sirven para combinar expresiones boolean
     
     // Y (AND)  con que alguno sea falso dara falso
     System.out.println(false && false);
     System.out.println(false && true);
     System.out.println(true && false);
     System.out.println(true && true);

     System.out.println(3 > 2 && 5 == 2 );

     // O (OR) con que alguno sea verdadero dara verdadero
     System.out.println(false || false);
     System.out.println(false || true);
     System.out.println(true || false);
     System.out.println(true || true);

     System.out.println(3 > 2 || 5 == 2 );

     // NO (NOT) gira el resultado

     // con &&
     System.out.println(!(false) && false);
     System.out.println(false && !(false));
     System.out.println(!(false && false));

     System.out.println(!(false) && true);
     System.out.println(false && !(true));
     System.out.println(!(false && true));

     System.out.println(!(true) && false);
     System.out.println(true && !(false));
     System.out.println(!(true && false));

     System.out.println(!(true) && true);
     System.out.println(true && !(true));
     System.out.println(!(true && true));

     System.out.println(!(3 > 2) && 5 == 2 );
     System.out.println(3 > 2 && !(5 == 2));
     System.out.println(!(3 > 2 && 5 == 2));


     // con ||
     System.out.println(!(false) || false);
     System.out.println(false || !(false));
     System.out.println(!(false || false));

     System.out.println(!(false) || true);
     System.out.println(false || !(true));
     System.out.println(!(false || true));

     System.out.println(!(true) || false);
     System.out.println(true || !(false));
     System.out.println(!(true || false));

     System.out.println(!(true) || true);
     System.out.println(true || !(true));
     System.out.println(!(true || true));

     System.out.println(!(3 > 2) || 5 == 2 );
     System.out.println(3 > 2 || !(5 == 2));
     System.out.println(!(3 > 2 || 5 == 2));

     // unarios: los que trabajan sobre unn solo operando

     System.out.println(b);
     System.out.println(+b);
     System.out.println(-b);
     System.out.println(++b);
     System.out.println(b);
     System.out.println(b++);
     System.out.println(--b);
     System.out.println(b--);
     
     
     //-----------------------------------------------------------------------------------------------------------------------------------------------
     
     // Cadenas de texto (String)

     // declaracion

     // una variable es de texto al momento de colocarle las comillas ""

     String a2 = "texto"; // esta es la forma mas rapida de escribir una variables de texto

     String b2 = new String("Texto");
     var c2 = new String("texto");
     
     // Concatenacion (operaciones basicas)

     //  para imprimir mi nombre y apellido y que no los imprima pegados puedo hacer el espacio en una variable

     String name2 = "Andres"; // String name = "Andres "
     String surname = "castro"; // o String surname = " castro"

     System.out.println(name2 + surname);
     System.out.println(name2 + " " + surname); // o tambien puedo hacer el espacio a la hora de imprimir

     // Lenght o longitud: directamente retorna la longitud de String (dice la cantidad de caracteres que tiene)

     System.out.println(name2.length()); //como Andres tiene 6 caracteres, esto imprimira el numero 6

     // charAt: sirve si solo quiero un caracter que esta en una posicion escrita en un numero entero
     // los caracteres empiezan en la posicion 0

     System.out.println(name2.charAt(0)); // imprimira la A

     System.out.println(name2.charAt(5)); // ahora quiero la s
     System.out.println(name2.charAt(name2.length() - 1)); // tambien puedo pedir un caracter haciendo una resta con lenght dentro de charAt
     System.out.println(name2.charAt(name2.length() - 2));

     // substring o sub cadena: Es un trozo de la cadena, puedes hacer una subcadena desde el indice o posicion en el que comienza
     // o desde el indice o posicion en el que comienza hasta el que termina

     System.out.println(name2.substring(0)); // Andres
     System.out.println(name2.substring(0, 5)); // Andre

     // toUpperCase/toLowerCase o mayusculas y minusculas
     // Sirven para transformar una variable de texto en toda mayuscula o en toda minuscula

     System.out.println(name2.toUpperCase()); // dara ANDRES
     System.out.println(name2.toLowerCase()); // dara andres

     // tambien puedo cambiar el valor de la variable por una de estas dos operaciones

     // name2 = name2.toUpperCase();
     // System.out.println(name2); // ahora name vale ANDRES

     // Contains o comprobar si contiene algo: para saber si una cadena de texto contiene algo

     System.out.println("Hola".contains("ola")); // dara true
     System.out.println("Hola".contains("e")); // dara false

     // Tambien se puede combinar con toUpperCase/toLowerCase
     System.out.println("Hola".toUpperCase().contains("A")); // dara true
     System.out.println("Hola".toLowerCase().contains("h")); // dara true

     // equals o comparacion: sirve para comparar dos cadenas de texto
     
     System.out.println(name2.equals("Andres")); // dara true
     System.out.println(name2.equals("andres")); // dara false porque no ignora las mayusculas y minusculas

     // si queremos que ignore las mayusculas y minusculas usamos ,equalsIgnoreCase()
     System.out.println(name2.equalsIgnoreCase("andres")); // dara true

     // == vs equals
              
     var a3 = "Andres";
     var b3 = "Andres"; // a3 y b3 son objetos identicos
     var c3 = new String("Andres"); // al colocar new String estoy creando un nuevo o diferente objeto

     System.out.println(a3 == b3); // dara true
     System.out.println(a3 == c3); // dara false
     System.out.println(a3.equals(c3)); // dara true
     
     // trim/replace

     // trim: sirven para limpiar las cadenas de texto de los espacios en blanco al principio y al final
     System.out.println(" Hola, soy Andres ".trim()); // dara Hola, soy Andres sin espacios al principio y al final

     // replace: sirve para reemplazar carecteres en concreto o si quiero acabar eliminado espacios
     System.out.println("Hola, soy Andres".replace(" ", "")); // dara Hola,soyAndres
     System.out.println("Hola, soy Andres".replace("Andres", "Castro")); // dara Hola, soy Castro

     // format: sirve para sustituir texto o numeros dentro de una cadena de texto
     // %s sirve para texto, %d sirve para numeros y %f sirve para los decimales

     System.out.println("Hola, soy Andres, tengo 18 años"); // esta es la manera normal

     var name3 = "Andres";
     var age2 = 18;
     System.out.println(String.format("Hola, soy %s, tengo %d años", name3, age2)); 
 
     //-----------------------------------------------------------------------------------------------------------------------------------------------
     
     // condicionales = nos permite tomar desiciones en el codigo, java va a ejecutar diferentes lineas de codigo, segun si la condicion se cumple o no

     // sentencia if , el se y else if
     // if: es para ejecutar el bloque si cumple una condicion
     // else: es por si se cumplio lo contrario de esa condicion
     // else if: es para agregar una segunda condicion despues de if

     var age3 = 18; // la condicion es si o no eres meyor de edad
     if (age3 > 18) {
      System.out.println("El usuario es mayor de edad"); // si age3 > 18 imprimira este
     } else if (age3 == 18) {
      System.out.println("El usuario acaba de cumplir la mayoria de edad"); // si age3 == 18 imprimira este
     } else {
      System.out.println("El usuario es menor de edad"); // si age3 < 18 imprimira este
     } 

     // sentencia switch , case , break y default
     // switch: al igual que if sirve para establecer una condicion, sirve para acabar revisando el valor de la variable
     // case: sirve para establecer cual es el valor que queremos saber si aplica a la condicion del switch
     // break: a diferencia del if que al cumplir una condicion no sigue revisando las otras, switch sigue imprimiendo sin importar el valor
     //        por eso se utiliza el break para romper esa ejecucion
     // default: sirve como un else, por si el valor dado no cumple con ningun case
     
     var day = 2;
     switch (day) {
      case 1:                         // si no colocamos break imprimira todos sin importar el valor
        System.out.println("Lunes");  // si day vale 1 imprimira Lunes
        break;                       
      case 2:
        System.out.println("Martes"); // si day vale 2 imprimira Martes
        break;
      case 3:
        System.out.println("Miercoles"); // si day vale imprimira Miercoles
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
        System.out.println("No es ni ningun dia de la semana"); // defauel sirve como un else, si day no vale ni 1, 2 o 3 etc, imprimira este
     }

     //-----------------------------------------------------------------------------------------------------------------------------------------------
     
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
     names4.replace("chino", "chino@gmail.com"); // lo va a ignorar porque este elemento fue eliminado antes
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
    
     //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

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